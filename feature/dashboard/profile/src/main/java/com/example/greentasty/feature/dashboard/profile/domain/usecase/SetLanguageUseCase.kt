package com.example.greentasty.feature.dashboard.profile.domain.usecase

import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.core.database.UserPreferencesDataSource
import com.example.greentasty.feature.dashboard.profile.domain.model.LanguageType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.koin.core.annotation.Factory

@Factory
class SetLanguageUseCase(
    private val userPreferencesDataSource: UserPreferencesDataSource
) : BaseUseCase<SetLanguageUseCase.Params, Unit>() {

    override suspend fun execute(params: Params) {
        userPreferencesDataSource.setLanguage(params.languageType.abb)
        withContext(Dispatchers.Main) {
            AppCompatDelegate.setApplicationLocales(
                LocaleListCompat.forLanguageTags(params.languageType.abb)
            )
        }
    }


    data class Params(
        val languageType: LanguageType,
    )
}