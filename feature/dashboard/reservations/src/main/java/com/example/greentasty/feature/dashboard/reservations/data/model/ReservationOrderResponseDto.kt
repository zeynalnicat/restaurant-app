package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class ReservationOrderResponseDto(
    @SerialName("orderId")
    val orderId: String? = null,
    @SerialName("dishId")
    val dishId: String? = null,
    @SerialName("customerName")
    val customerName: String? = null,
    @SerialName("tableNumber")
    val tableNumber: Int? = null,
    @SerialName("locationName")
    val locationName: String? = null,
    @SerialName("date")
    val date: String? = null,
    @SerialName("timeFrom")
    val timeFrom: String? = null,
    @SerialName("orderStatus")
    val orderStatus: String? = null,
    @SerialName("items")
    val items: List<OrderItemDto>? = null
)


