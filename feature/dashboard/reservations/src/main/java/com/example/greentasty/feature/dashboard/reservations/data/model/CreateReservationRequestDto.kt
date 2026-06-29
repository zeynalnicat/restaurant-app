package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CreateReservationRequestDto(
    @SerialName("guestType") val guestType: String,
    @SerialName("customerId") val customerId: String? = null,
    @SerialName("tableId") val tableId: String,
    @SerialName("timeSlotId") val timeSlotId: String,
    @SerialName("date") val date: String,
    @SerialName("guests") val guests: Int,
)
