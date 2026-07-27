import kotlinx.serialization.Serializable

@Serializable
sealed interface AppRoute {
    @Serializable
    data object Splash : AppRoute

    @Serializable
    data object Login : AppRoute

    @Serializable
    data object Register : AppRoute

    @Serializable
    data object BookTableGraph : AppRoute

    @Serializable
    data object BookTable : AppRoute

    @Serializable
    data object ReservationsGraph : AppRoute {

        @Serializable
        data object Reservations : AppRoute

        @Serializable
        data class Cart(val reservationId: String = "") : AppRoute
    }


    @Serializable
    data object HomeGraph : AppRoute

    @Serializable
    data class Home(
        val anonymousFeedbackReservationId: String? = null,
        val anonymousFeedbackToken: String? = null,
    ) : AppRoute

    @Serializable
    data class Menu(val locationId: String = "", val reservationId: String = "") : AppRoute

    @Serializable
    data class Location(val locationId: String) : AppRoute

    @Serializable
    data object CartGraph : AppRoute

    @Serializable
    data object Cart : AppRoute

    @Serializable
    data object ProfileGraph : AppRoute


    @Serializable
    data object ResetPassword : AppRoute

    @Serializable
    data class VerifyEmail(val email: String,val fromLogin: Boolean = false) : AppRoute

    @Serializable
    data object Profile : AppRoute
}
