package com.example.greentasty

import NetworkModule
import android.app.Application
import com.example.greentasty.core.database.injection.DatabaseModule
import com.example.greentasty.feature.auth.login.injection.LoginModule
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
                LoginModule().module,
                NetworkModule().module,
                DatabaseModule().module
            )
        }
    }
}
