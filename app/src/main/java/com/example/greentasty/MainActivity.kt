package com.example.greentasty

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.app.LocaleManagerCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

class MainActivity : ComponentActivity() {
    override fun attachBaseContext(newBase: Context) {
        val locales = LocaleManagerCompat.getApplicationLocales(newBase)
        if (!locales.isEmpty) {
            val configuration = Configuration(newBase.resources.configuration)
            configuration.setLocales(locales.unwrap() as? android.os.LocaleList)
            val localeContext = newBase.createConfigurationContext(configuration)
            super.attachBaseContext(localeContext)
        } else {
            super.attachBaseContext(newBase)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()

        splashScreen.setKeepOnScreenCondition { false }
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            App()
        }
    }
}
