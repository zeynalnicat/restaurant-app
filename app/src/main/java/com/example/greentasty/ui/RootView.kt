package com.example.greentasty.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.navigation.compose.currentBackStackEntryAsState
import AppRoute
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.ui.res.stringResource
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.greentasty.feature.auth.login.presentation.LoginScreen
import com.example.greentasty.navigation.BottomTabs
import com.example.greentasty.navigation.MainRoutes
import com.example.greentasty.uikit.components.base.BaseScaffold
import com.example.greentasty.uikit.components.providers.LocalNavigation
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.example.register.RegistrationScreen

@Composable
fun RootView() {

    val navController = LocalNavigation.current.navController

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

            val currentBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = currentBackStackEntry?.destination?.route

            val hiddenRoutes = listOf(
                AppRoute.Login::class.qualifiedName,
                AppRoute.Splash::class.qualifiedName,
                AppRoute.Register::class.qualifiedName
            )

            BaseScaffold(
                modifier = Modifier.navigationBarsPadding(),
                containerColor = BaseTheme.palette.neutral100,
                bottomBar = {
                    if (currentRoute !in hiddenRoutes) {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(BaseTheme.palette.neutral0)
                        ) {

                            NavigationBar(
                                tonalElevation = BaseTheme.dimens.dp8,
                                modifier = Modifier.background(BaseTheme.palette.neutral0),
                                containerColor = BaseTheme.palette.neutral0,
                            ) {
                                BottomTabs.entries.forEach { route ->
                                    val isSelected =
                                        currentRoute == route.route::class.qualifiedName

                                    NavigationBarItem(
                                        selected = isSelected,
                                        onClick = {
                                            if (!isSelected) {
                                                navController.navigate(route.route)
                                            }
                                        },
                                        icon = {
                                            Icon(
                                                contentDescription = stringResource(route.titleRes),
                                                painter = painterResource(route.icon),
                                                tint = if (isSelected)
                                                    BaseTheme.palette.green200
                                                else
                                                    BaseTheme.palette.neutral600
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = stringResource(route.titleRes),
                                                style = BaseTheme.style.s12Medium.copy(
                                                    color = if (isSelected)
                                                        BaseTheme.palette.green200
                                                    else BaseTheme.palette.neutral600
                                                )
                                            )
                                        },
                                        alwaysShowLabel = true,
                                        colors = NavigationBarItemDefaults.colors(
                                            indicatorColor = Color.Transparent,
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            ) {
                MainRoutes(navController = navController)
            }

        }
    }
}
