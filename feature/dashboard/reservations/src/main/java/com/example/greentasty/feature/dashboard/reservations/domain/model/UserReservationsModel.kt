package com.example.greentasty.feature.dashboard.reservations.domain.model

import com.example.greentasty.core.common.util.DateTimeUtils

data class UserReservationModel(
    val reservationId: String,
    val locationName: String,
    val date: String,
    val locationId: String,
    val timeFrom: String,
    val timeTo: String,
    val guests: Int,
    val tableNumber: Int,
    val status: ReservationStatus,
    val availableActions: List<ReservationActions>,
    val canPreOrder: Boolean,
    val hasPreOrder: Boolean,
) {
    val displayDate: String
        get() = DateTimeUtils.formatToDisplayDate(date)

    companion object {
        val mock = UserReservationModel(
            reservationId = "1",
            locationName = "Khatai strict, 52",
            date = "Mar 14, 2028",
            timeFrom = "12:15 p.m.",
            timeTo = "1:45 p.m.",
            guests = 4,
            tableNumber = 1,
            status = ReservationStatus.RESERVED,
            availableActions = listOf(ReservationActions.CANCEL, ReservationActions.EDIT),
            canPreOrder = true,
            hasPreOrder = false,
            locationId = "1"

        )
    }
}

enum class ReservationActions(val title: String) {
    CANCEL("Cancel"),
    EDIT("Edit"),
    LEAVE_FEEDBACK("Leave feedback"),
    UPDATE_FEEDBACK("Update feedback"),
    PRE_ORDER("Pre-order"),
    CREATE_ORDER("Create order"),
    EDIT_ORDER("Edit order"),
    EDIT_PRE_ORDER("Edit pre-order"),
    ANONYMOUS_FEEDBACK("Close order")
}

enum class ReservationStatus(val title: String) {
    RESERVED("Reserved"),
    CANCELLED("Cancelled"),
    COMPLETED("Completed"),
    IN_PROGRESS("In Progress"),
    FINISHED("Finished"),
    UNKNOWN("Unknown")
}