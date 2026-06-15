package com.example.greentasty.feature.dashboard.reservations.domain.model

data class ReservationsModel(
    val reservationId: String,
    val locationName: String,
    val date: String,
    val timeFrom: String,
    val timeTo: String,
    val guests: Int,
    val tableNumber: Int,
    val status: ReservationStatus,
    val availableActions: List<ReservationActions>
)

enum class ReservationActions{
    CANCEL,
    EDIT
}

enum class ReservationStatus(val title:String){
    RESERVED("Reserved"),
    CANCELLED("Cancelled"),
    COMPLETED("Completed"),
    IN_PROGRESS("In Progress")
}