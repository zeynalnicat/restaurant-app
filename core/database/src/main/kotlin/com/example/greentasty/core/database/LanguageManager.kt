package com.example.greentasty.core.database

import android.app.LocaleManager
import android.content.Context
import android.os.Build
import android.os.LocaleList
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single

@Single
class LanguageManager(
    private val context: Context,
    private val userPreferencesDataSource: UserPreferencesDataSource,
    @Named("appScope") private val appScope: CoroutineScope
) {

    val currentLanguage = userPreferencesDataSource.localeFlow.stateIn(
        appScope,
        started = SharingStarted.Eagerly,
        initialValue = getCurrentLanguage(),

        )

    suspend fun changeLanguage(languageCode: String) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            context.getSystemService(LocaleManager::class.java).applicationLocales =
                LocaleList.forLanguageTags(languageCode)

            userPreferencesDataSource.setLocale(languageCode)


        } else {
            AppCompatDelegate.setApplicationLocales(
                LocaleListCompat.forLanguageTags(languageCode)
            )
            userPreferencesDataSource.setLocale(languageCode)
        }
    }

    fun getCurrentLanguage(): String {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val locales = context.getSystemService(LocaleManager::class.java).applicationLocales
            if (!locales.isEmpty) locales[0].language else "en"
        } else {
            val locales = AppCompatDelegate.getApplicationLocales()
            if (!locales.isEmpty) locales[0]?.language ?: "en" else "en"
        }
    }
}