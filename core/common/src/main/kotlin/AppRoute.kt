import kotlinx.serialization.Serializable

sealed interface AppRoute {
    @Serializable
    data object Splash : AppRoute

    @Serializable
    data object Login : AppRoute

    @Serializable
    data object Register : AppRoute
    @Serializable
    data object Home : AppRoute

    @Serializable
    data object BookTable : AppRoute

    @Serializable
    data object Reservations : AppRoute

    @Serializable
    data object Profile : AppRoute
}