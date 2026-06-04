package com.example.greentasty.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.greentasty.feature.auth.login.presentation.LoginScreen
import com.example.greentasty.navigation.AppRoute
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.example.register.RegistrationScreen

@Composable
fun RootView() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoute.Splash,
        modifier = Modifier
            .fillMaxSize()
            .background(BaseTheme.palette.neutral100)
    ) {
        composable<AppRoute.Splash> {
            SplashScreen(
                onNavigateNext = {
                    navController.navigate(AppRoute.Login) {
                        popUpTo(AppRoute.Splash) { inclusive = true }
                    }
                }
            )
        }

        composable<AppRoute.Register> {
            RegistrationScreen()
        }

        composable<AppRoute.Login> {
            LoginScreen()
        }

        composable<AppRoute.Home> {
            // Home Screen Content
        }
    }
}
