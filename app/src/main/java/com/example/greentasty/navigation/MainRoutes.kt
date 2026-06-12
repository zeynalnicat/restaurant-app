package com.example.greentasty.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.feature.auth.login.presentation.LoginScreen
import com.example.greentasty.feature.dashboard.book_table.presentation.BookTableScreen
import com.example.greentasty.feature.dashboard.home.presentation.HomeScreen
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileScreen
import com.example.greentasty.feature.dashboard.reservations.presentation.ReservationsScreen
import com.example.greentasty.ui.SplashScreen
import com.example.greentasty.uikit.foundation.constants.Drawables
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import AppRoute
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.feature.dashboard.location.presentation.LocationScreen
import com.example.greentasty.feature.dashboard.menu.presentation.MenuScreen
import com.example.greentasty.uikit.components.AuthRequiredBottomSheet
import com.example.greentasty.uikit.components.providers.LocalAccountInfo
import com.example.register.ui.RegistrationScreen
import kotlinx.coroutines.delay
import kotlin.reflect.KClass



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainRoutes(isChecking: Boolean, navController: NavHostController) {


    val accountInfo = LocalAccountInfo.current




    NavHost(
        navController = navController,
        startDestination = AppRoute.Splash,
        modifier = Modifier
            .fillMaxSize()
            .background(BaseTheme.palette.neutral100)
    ) {
        composable<AppRoute.Splash> {

            LaunchedEffect(isChecking, accountInfo.role) {
                delay(2000L)
                if (!isChecking) {
                    if (accountInfo.role == AuthenticationRole.AUTHENTICATED || accountInfo.role == AuthenticationRole.GUEST) {
                        navController.navigate(AppRoute.HomeGraph.Home) {
                            popUpTo(AppRoute.Splash) { inclusive = true }
                        }
                    } else {
                        navController.navigate(AppRoute.Login) {
                            popUpTo(AppRoute.Splash) { inclusive = true }
                        }
                    }
                }
            }

            SplashScreen()
        }

        composable<AppRoute.Register> {
            RegistrationScreen()
        }

        composable<AppRoute.Login> {
            LoginScreen()
        }

        composable<AppRoute.HomeGraph.Home> {
            HomeScreen()
        }

        composable<AppRoute.BookTable> {
            BookTableScreen()
        }

        composable<AppRoute.Reservations> {
            ReservationsScreen()
        }

        composable<AppRoute.Profile> {
            ProfileScreen()

        }

        composable<AppRoute.HomeGraph.Menu> {
            MenuScreen()
        }

        composable<AppRoute.HomeGraph.Location> {
            LocationScreen(
                locationId = it.arguments?.getString("locationId") ?: ""
            )
        }
    }
}
