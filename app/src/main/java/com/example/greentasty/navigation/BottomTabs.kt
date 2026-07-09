package com.example.greentasty.navigation

import AppRoute
import com.example.greentasty.core.common.constants.Strings
import com.example.greentasty.uikit.foundation.constants.Drawables
import kotlin.reflect.KClass

enum class BottomTabs(
    val route: AppRoute,
    val graphRoute: KClass<out AppRoute>,
    val titleRes: Int,
    val icon: Int,
) {
    Home(
        route = AppRoute.HomeGraph.Home,
        graphRoute = AppRoute.HomeGraph::class,
        titleRes = Strings.home_title,
        icon = Drawables.icon_home,
    ),
    BookTable(
        route = AppRoute.BookTable,
        graphRoute = AppRoute.BookTable::class,
        titleRes = Strings.book_table_title,
        icon = Drawables.icon_book_table,
    ),
    Cart(
        route = AppRoute.Cart,
        graphRoute = AppRoute.Cart::class,
        titleRes = Strings.cart_title,
        icon = Drawables.icon_cart,
    ),
    Reservations(
        AppRoute.ReservationsGraph.Reservations,
        AppRoute.ReservationsGraph::class,
        Strings.reservations_title,
        Drawables.icon_reservation
    ),
    Profile(
        AppRoute.Profile,
        AppRoute.Profile::class,
        Strings.profile_title,
        Drawables.icon_profile
    )
}