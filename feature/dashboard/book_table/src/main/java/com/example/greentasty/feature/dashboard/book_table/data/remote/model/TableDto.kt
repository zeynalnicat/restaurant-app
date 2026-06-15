package com.example.greentasty.feature.dashboard.book_table.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TableDto(
    @SerialName("tableId")
    val tableId: String,
    @SerialName("tableNumber")
    val tableNumber: Int,
    @SerialName("capacity")
    val capacity: Int,
    @SerialName("locationAddress")
    val locationAddress: String,
    @SerialName("imageUrl")
    val imageUrl: String,
    @SerialName("date")
    val date: String,
    @SerialName("availableSlots")
    val availableSlots: List<TimeSlotDto>
)