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
        route = AppRoute.HomeGraph,
        graphRoute = AppRoute.HomeGraph::class,
        titleRes = Strings.home_title,
        icon = Drawables.icon_home,
    ),
    BookTable(
        route = AppRoute.BookTableGraph,
        graphRoute = AppRoute.BookTableGraph::class,
        titleRes = Strings.book_table_title,
        icon = Drawables.icon_book_table,
    ),
    Cart(
        route = AppRoute.CartGraph,
        graphRoute = AppRoute.CartGraph::class,
        titleRes = Strings.cart_title,
        icon = Drawables.icon_cart,
    ),
    Reservations(
        route = AppRoute.ReservationsGraph,
        graphRoute = AppRoute.ReservationsGraph::class,
        titleRes = Strings.reservations_title,
        icon = Drawables.icon_reservation
    ),
    Profile(
        route = AppRoute.ProfileGraph,
        graphRoute = AppRoute.ProfileGraph::class,
        titleRes = Strings.profile_title,
        icon = Drawables.icon_profile
    )
}