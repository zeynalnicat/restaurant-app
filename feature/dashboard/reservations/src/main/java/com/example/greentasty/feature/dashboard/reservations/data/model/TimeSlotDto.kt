package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TimeSlotDto(
    @SerialName("id")
    val id: String,
    @SerialName("from")
    val from: String,
    @SerialName("to")
    val to: String
)
