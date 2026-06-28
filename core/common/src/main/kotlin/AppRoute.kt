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


    @Serializable
    sealed interface HomeGraph : AppRoute {
        @Serializable
        data object Home : HomeGraph


        @Serializable
        data class Menu(val locationId: String = "",val reservationId:String = "") : HomeGraph

        @Serializable
        data class Location(val locationId: String) : HomeGraph

    }

    @Serializable
    data object Cart:AppRoute

    @Serializable
    data object Profile : AppRoute
}
