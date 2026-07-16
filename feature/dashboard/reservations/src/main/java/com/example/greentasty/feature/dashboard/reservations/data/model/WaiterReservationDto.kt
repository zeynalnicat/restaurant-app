package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WaiterReservationDto(
    @SerialName("reservationId")
    val reservationId: String? = null,
    @SerialName("locationAddress")
    val locationAddress: String? = null,
    @SerialName("locationId")
    val locationId: String? = null,
    @SerialName("date")
    val date: String? = null,
    @SerialName("timeSlot")
    val timeSlot: TimeSlotDto? = null,
    @SerialName("preOrdersCount")
    val preOrdersCount: Int? = null,
    @SerialName("hasPreOrders")
    val hasPreOrders: Boolean? = null,
    @SerialName("clientId")
    val clientId: String? = null,
    @SerialName("clientName")
    val clientName: String? = null,
    @SerialName("clientSurname")
    val clientSurname: String? = null,
    @SerialName("clientRole")
    val clientRole: String? = null,
    @SerialName("guestType")
    val guestType: String? = null,
    @SerialName("visitorNumber")
    val visitorNumber: Int? = null,
    @SerialName("guestsCount")
    val guestsCount: Int? = null,
    @SerialName("tableNumber")
    val tableNumber: Int? = null,
    @SerialName("status")
    val status: String? = null,
    @SerialName("availableActions")
    val availableActions: List<String>? = null
)
