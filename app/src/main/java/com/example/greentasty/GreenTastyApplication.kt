package com.example.greentasty

import com.example.greentasty.core.network.NetworkModule
import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import com.example.greentasty.core.database.UserPreferencesDataSource
import com.example.greentasty.core.database.injection.DatabaseModule
import com.example.greentasty.di.RootModule
import com.example.greentasty.feature.auth.login.injection.LoginModule
import com.example.greentasty.feature.dashboard.book_table.injection.BookTableModule
import com.example.greentasty.feature.dashboard.cart.injection.CartModule
import com.example.greentasty.feature.dashboard.injection.HomeModule
import com.example.greentasty.feature.dashboard.profile.injection.ProfileModule
import com.example.greentasty.feature.dashboard.reservations.injection.ReservationsModule
import com.example.register.injection.RegisterModule
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.runBlocking
import org.koin.android.ext.android.inject
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.ksp.generated.module

class GreenTastyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@GreenTastyApplication)
            modules(
                RegisterModule().module,
                LoginModule().module,
                BookTableModule().module,
                ReservationsModule().module,
                ProfileModule().module,
                HomeModule().module,
                NetworkModule().module,
                DatabaseModule().module,
                RootModule().module,
                CartModule().module
            )
        }
        applyStoredLocale()
    }

    private fun applyStoredLocale() {
        val prefs: UserPreferencesDataSource by inject()
        val code = runBlocking { prefs.language.firstOrNull() }
        code?.let {
            if (it.isNotEmpty()) {
                AppCompatDelegate.setApplicationLocales(
                    LocaleListCompat.forLanguageTags(it)
                )
            }
        }
    }
}
