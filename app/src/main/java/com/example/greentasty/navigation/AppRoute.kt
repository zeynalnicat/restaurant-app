package com.example.greentasty.navigation

import kotlinx.serialization.Serializable

sealed interface AppRoute {
    @Serializable
    data object Splash : AppRoute

    @Serializable
    data object AuthGraph : AppRoute

    @Serializable
    data object MainGraph : AppRoute

    @Serializable
    data object Login : AppRoute

    @Serializable
    data object Register : AppRoute
    @Serializable
    data object Home : AppRoute
}
