package com.example.greentasty.feature.dashboard.reservations.domain.model

import com.example.greentasty.core.common.util.DateTimeUtils

data class WaiterReservationModel(
    val reservationId: String,
    val locationAddress: String,
    val locationId:String,
    val date: String,
    val timeSlot: TimeSlotModel,
    val preOrdersCount: Int,
    val hasPreOrders: Boolean,
    val clientId: String?,
    val clientName: String?,
    val clientSurname: String?,
    val clientRole: String?,
    val guestType: String?,
    val visitorNumber: Int?,
    val guestsCount: Int,
    val tableNumber: Int,
    val status: ReservationStatus,
    val availableActions: List<ReservationActions>,
) {
    val guestTypeLabel: String?
        get() = when (guestType?.uppercase()) {
            "VISITOR" -> "Visitor ${visitorNumber ?: ""}".trim()
            "EXISTING_CUSTOMER","EXISTING CUSTOMER" -> "Customer"
            else -> null
        }

    val displayName: String?
        get() = if (!clientName.isNullOrBlank()) {
            "$clientName ${clientSurname.orEmpty()}".trim()
        } else null

    val displayDate: String
        get() = DateTimeUtils.formatToDisplayDate(date)
}
