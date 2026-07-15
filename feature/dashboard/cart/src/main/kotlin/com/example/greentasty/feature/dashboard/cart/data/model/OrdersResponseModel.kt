package com.example.greentasty.feature.dashboard.cart.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class OrdersResponseModel(

    @SerialName("preOrderId")
    val id: String?=null,
    @SerialName("reservationId")
    val reservationId: String?=null,
    @SerialName("locationId")
    val locationId: String?=null,
    @SerialName("locationName")
    val locationName: String?=null,
    @SerialName("tableNumber")
    val tableNumber: Int?=null,
    @SerialName("address")
    val address: String?=null,
    @SerialName("date")
    val date: String?=null,
    @SerialName("timeFrom")
    val timeFrom: String?=null,
    @SerialName("state")
    val state: String?=null,
    @SerialName("items")
    val dishItems: List<OrderDishResponseModel>? = null,

    )
