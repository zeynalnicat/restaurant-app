package com.example.greentasty.feature.dashboard.book_table.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TableDto(
    @SerialName("tableId")
    val tableId: String? = null,
    @SerialName("tableNumber")
    val tableNumber: Int? = null,
    @SerialName("capacity")
    val capacity: Int? = null,
    @SerialName("locationAddress")
    val locationAddress: String? = null,
    @SerialName("locationId")
    val locationId: String? = null,
    @SerialName("imageUrl")
    val imageUrl: String? = null,
    @SerialName("date")
    val date: String? = null,
    @SerialName("availableSlots")
    val availableSlots: List<TimeSlotDto>? = null
)