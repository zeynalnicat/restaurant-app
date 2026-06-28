package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TableDto(
    @SerialName("id")
    val id: String,
    @SerialName("tableNumber")
    val tableNumber: Int,
    @SerialName("capacity")
    val capacity: Int
)
