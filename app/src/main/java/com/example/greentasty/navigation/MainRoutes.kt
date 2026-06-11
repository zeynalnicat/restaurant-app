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
import androidx.compose.runtime.LaunchedEffect
import com.example.greentasty.feature.dashboard.location.presentation.LocationScreen
import com.example.greentasty.feature.dashboard.menu.presentation.MenuScreen
import com.example.register.ui.RegistrationScreen
import kotlinx.coroutines.delay
import kotlin.reflect.KClass

enum class BottomTabs(
    val route: AppRoute,
    val titleRes: Int,
    val icon: Int,
    val graphRoutes: List<KClass<out AppRoute>> = emptyList()
) {
    Home(
        route = AppRoute.HomeGraph.Home,
        titleRes = Strings.home_title,
        icon = Drawables.icon_home,
        graphRoutes = listOf(
            AppRoute.HomeGraph.Home::class,
            AppRoute.HomeGraph.Menu::class,
            AppRoute.HomeGraph.Location::class
        )
    ),
    BookTable(AppRoute.BookTable, Strings.book_table_title, Drawables.icon_book_table),
    Reservations(AppRoute.Reservations, Strings.reservations_title, Drawables.icon_reservation),
    Profile(AppRoute.Profile, Strings.profile_title, Drawables.icon_profile)
}

@Composable
fun MainRoutes(isAuthorized: Boolean, isChecking: Boolean, navController: NavHostController) {


    NavHost(
        navController = navController,
        startDestination = AppRoute.Splash,
        modifier = Modifier
            .fillMaxSize()
            .background(BaseTheme.palette.neutral100)
    ) {
        composable<AppRoute.Splash> {

            LaunchedEffect(isChecking, isAuthorized) {
                delay(2000L)
                if (!isChecking) {
                    if (isAuthorized) {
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

            SplashScreen(

            )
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
