package com.example.greentasty.navigation

import AppRoute
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.foundation.constants.Drawables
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
    Cart(AppRoute.Cart, Strings.cart_title, Drawables.icon_cart),
    Reservations(AppRoute.Reservations, Strings.reservations_title, Drawables.icon_reservation),
    Profile(AppRoute.Profile, Strings.profile_title, Drawables.icon_profile)

}