package com.example.greentasty.feature.dashboard.cart.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class OrdersResponseModel(

    @SerialName("id")
    val id: String?=null,
    @SerialName("reservationId")
    val reservationId: String?=null,
    @SerialName("address")
    val address: String?=null,
    @SerialName("date")
    val date: String?=null,
    @SerialName("timeSlot")
    val timeSlot: String?=null,
    @SerialName("state")
    val state: String?=null,
    @SerialName("dishItems")
    val dishItems: List<OrderDishResponseModel>? = null,

    )
