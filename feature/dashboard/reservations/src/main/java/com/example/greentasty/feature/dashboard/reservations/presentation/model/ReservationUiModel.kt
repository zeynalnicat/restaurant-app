package com.example.greentasty.feature.dashboard.reservations.presentation.model

import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationActions
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationStatus

data class ReservationCardUiModel(
    val reservationId: String,
    val tableNumber: Int,
    val status: ReservationStatus,
    val locationName: String,
    val displayDate: String,
    val timeFrom: String,
    val timeTo: String,
    val guests: Int,
    val availableActions: List<ReservationActions>,
    // optional (waiter-only) — null for users
    val guestTypeLabel: String? = null,
    val displayName: String? = null,
    val hasPreOrders: Boolean = false,
    val preOrdersCount: Int = 0,
    val locationId: String? = null,
    val canCloseOrder: Boolean = false
) {
    companion object {
        val mock = ReservationCardUiModel(
            reservationId = "1",
            tableNumber = 1,
            status = ReservationStatus.RESERVED,
            locationName = "48 Nizami Street, Baku",
            displayDate = "Oct 12, 2024",
            timeFrom = "10:30 a.m.",
            timeTo = "12:00 p.m.",
            guests = 4,
            availableActions = listOf(ReservationActions.CANCEL, ReservationActions.EDIT),
            guestTypeLabel = "Customer",
            displayName = "Zlatan Ibra",
            locationId = "a23",
            canCloseOrder = true
        )
    }
}
