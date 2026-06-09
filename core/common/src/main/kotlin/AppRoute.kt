import kotlinx.serialization.Serializable

sealed interface AppRoute {
    @Serializable
    data object Splash : AppRoute

    @Serializable
    data object Login : AppRoute

    @Serializable
    data object Register : AppRoute

    @Serializable
    data object BookTable : AppRoute

    @Serializable
    data object Reservations : AppRoute


    sealed interface HomeGraph:AppRoute {
        @Serializable
        data object Home : HomeGraph


        @Serializable
        data object Menu : HomeGraph


    }

    @Serializable
    data object Profile : AppRoute
}
