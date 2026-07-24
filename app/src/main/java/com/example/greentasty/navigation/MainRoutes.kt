package com.example.greentasty.navigation

import AppRoute
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.navigation
import androidx.navigation.toRoute
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.feature.auth.login.presentation.LoginScreen
import com.example.greentasty.feature.auth.reset_password.presentation.ResetPasswordScreen
import com.example.greentasty.feature.dashboard.book_table.presentation.book_table.BookTableScreen
import com.example.greentasty.feature.dashboard.cart.presentation.CartScreen
import com.example.greentasty.feature.dashboard.home.presentation.HomeScreen
import com.example.greentasty.feature.dashboard.location.presentation.LocationScreen
import com.example.greentasty.feature.dashboard.menu.presentation.MenuScreen
import com.example.greentasty.feature.dashboard.profile.presentation.ProfileScreen
import com.example.greentasty.feature.dashboard.reservations.presentation.ReservationsScreen
import com.example.greentasty.ui.SplashScreen
import com.example.greentasty.uikit.foundation.theme.BaseTheme
import com.example.register.ui.RegistrationScreen
import com.example.register.ui.VerifyRegistrationScreen
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds


@Composable
fun MainRoutes(
    isChecking: Boolean,
    role: AuthenticationRole,
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = AppRoute.Splash,
        modifier = Modifier
            .fillMaxSize()
            .background(BaseTheme.palette.neutral100)
    ) {
        composable<AppRoute.Splash> {
            LaunchedEffect(isChecking, role) {
                delay(2000L.milliseconds)
                if (!isChecking) {
                    navController.navigate(AppRoute.HomeGraph) {
                        popUpTo(AppRoute.Splash) { inclusive = true }
                    }
                }
            }
            SplashScreen()
        }

        composable<AppRoute.Login> { LoginScreen() }
        composable<AppRoute.Register> { RegistrationScreen() }
        composable<AppRoute.VerifyEmail> { backStackEntry ->
            val args: AppRoute.VerifyEmail = backStackEntry.toRoute()
            VerifyRegistrationScreen(email = args.email,fromLogin = args.fromLogin)
        }

        composable<AppRoute.ResetPassword> { ResetPasswordScreen() }


        // nested graph for home tab
        navigation<AppRoute.HomeGraph>(
            startDestination = AppRoute.Home()
        ) {
            composable<AppRoute.Home> { backStackEntry ->
                val args: AppRoute.Home = backStackEntry.toRoute()
                HomeScreen(
                    anonymousFeedbackReservationId = args.anonymousFeedbackReservationId,
                    anonymousFeedbackToken = args.anonymousFeedbackToken,
                )
            }

            composable<AppRoute.Menu> { backStackEntry ->
                val args: AppRoute.Menu = backStackEntry.toRoute()
                MenuScreen(
                    locationId = args.locationId,
                    reservationId = args.reservationId,
                )
            }

            composable<AppRoute.Location> { backStackEntry ->
                val args: AppRoute.Location = backStackEntry.toRoute()
                LocationScreen(locationId = args.locationId)
            }
        }

        navigation<AppRoute.BookTableGraph>(
            startDestination = AppRoute.BookTable
        ) {
            composable<AppRoute.BookTable> { BookTableScreen() }
        }
        navigation<AppRoute.CartGraph>(
            startDestination = AppRoute.Cart
        ) {
            composable<AppRoute.Cart> { CartScreen() }
        }

        navigation<AppRoute.ReservationsGraph>(
            startDestination = AppRoute.ReservationsGraph.Reservations
        ) {
            composable<AppRoute.ReservationsGraph.Reservations> { ReservationsScreen() }
            composable<AppRoute.ReservationsGraph.Cart> { backStackEntry ->

                val args: AppRoute.ReservationsGraph.Cart = backStackEntry.toRoute()

                CartScreen(
                    reservationId = args.reservationId,
                )
            }
        }
        navigation<AppRoute.ProfileGraph>(
            startDestination = AppRoute.Profile
        ) {
            composable<AppRoute.Profile> { ProfileScreen() }
        }

    }
}
