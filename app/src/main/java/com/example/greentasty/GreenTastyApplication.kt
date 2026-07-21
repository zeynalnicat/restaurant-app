package com.example.greentasty

import android.app.Application
import com.example.greentasty.core.common.injection.CommonModule
import com.example.greentasty.core.database.injection.DatabaseModule
import com.example.greentasty.core.network.NetworkModule
import com.example.greentasty.di.RootModule
import com.example.greentasty.feature.auth.login.injection.LoginModule
import com.example.greentasty.feature.dashboard.book_table.injection.BookTableModule
import com.example.greentasty.feature.dashboard.cart.injection.CartModule
import com.example.greentasty.feature.dashboard.injection.HomeModule
import com.example.greentasty.feature.dashboard.profile.injection.ProfileModule
import com.example.greentasty.feature.dashboard.reservations.injection.ReservationsModule
import com.example.greentasty.feature.dashboard.shared.injection.SharedModule
import com.example.greentasty.feature.auth.reset_password.injection.ResetPasswordModule
import com.example.register.injection.RegisterModule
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
                SharedModule().module,
                ProfileModule().module,
                HomeModule().module,
                NetworkModule().module,
                DatabaseModule().module,
                RootModule().module,
                CartModule().module,
                CommonModule().module,
                SharedModule().module,
                ResetPasswordModule().module
            )
        }
    }

}
