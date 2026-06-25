package com.example.greentasty.feature.dashboard.reservations.domain.model

data class UserReservationsModel(
    val reservationId: String,
    val locationName: String,
    val date: String,
    val timeFrom: String,
    val timeTo: String,
    val guests: Int,
    val tableNumber: Int,
    val status: ReservationStatus,
    val availableActions: List<ReservationActions>
) {

    companion object {
        val mock = UserReservationsModel(
            reservationId = "1",
            locationName = "Khatai strict, 52",
            date = "Mar 14, 2028",
            timeFrom = "12:15 p.m.",
            timeTo = "1:45 p.m.",
            guests = 4,
            tableNumber = 1,
            status = ReservationStatus.RESERVED,
            availableActions = listOf(ReservationActions.CANCEL, ReservationActions.EDIT)

        )
    }

}

enum class ReservationActions(val title: String) {
    CANCEL("Cancel"),
    EDIT("Edit"),
    LEAVE_FEEDBACK("Leave feedback"),
    UPDATE_FEEDBACK("Update feedback"),
    PRE_ORDER("Pre-order")
}

enum class ReservationStatus(val title: String) {
    RESERVED("Reserved"),
    CANCELLED("Cancelled"),
    COMPLETED("Completed"),
    IN_PROGRESS("In Progress")
}