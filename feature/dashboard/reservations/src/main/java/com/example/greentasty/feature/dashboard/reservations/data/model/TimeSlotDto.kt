package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TimeSlotDto(
    @SerialName("timeSlotId")
    val id: String,
    @SerialName("timeFrom")
    val from: String,
    @SerialName("timeTo")
    val to: String
)
