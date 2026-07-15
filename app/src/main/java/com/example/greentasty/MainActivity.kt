package com.example.greentasty

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.greentasty.core.common.DeepLinkHandler
import com.example.greentasty.core.database.UserPreferencesDataSource
import com.example.greentasty.uikit.foundation.constants.ThemeMode
import org.koin.android.ext.android.inject

class MainActivity : ComponentActivity() {

    private val userPreferencesDataSource: UserPreferencesDataSource by inject()
    private val deepLinkHandler: DeepLinkHandler by inject()


    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        splashScreen.setKeepOnScreenCondition { false }
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        deepLinkHandler.handleIntent(intent)

        setContent {
            val themeMode by userPreferencesDataSource.themeModeFlow
                .collectAsStateWithLifecycle(initialValue = ThemeMode.LIGHT)

            App(themeMode = themeMode)
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent) // update stored intent
        deepLinkHandler.handleIntent(intent)
    }
}
