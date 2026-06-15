package com.example.greentasty.feature.dashboard.book_table.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TimeSlotDto(
    @SerialName("timeSlotId")
    val timeSlotId: String,
    @SerialName("from")
    val from: String,
    @SerialName("to")
    val to: String
)