package com.example.greentasty.feature.dashboard.cart.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class OrdersResponseModel(

    @SerialName("preOrderId")
    val preOrderId: String?=null,
    @SerialName("reservationId")
    val reservationId: String?=null,
    @SerialName("locationName")
    val locationName: String?=null,
    @SerialName("locationId")
    val locationId:String? = null,
    @SerialName("address")
    val address: String?=null,
    @SerialName("date")
    val date: String?=null,
    @SerialName("timeFrom")
    val timeFrom: String?=null,
    @SerialName("tableNumber")
    val tableNumber: Int?=null,
    @SerialName("preOrderStatus")
    val preOrderStatus: String?=null,
    @SerialName("items")
    val items: List<OrderDishResponseModel>? = null,
    @SerialName("totalPrice")
    val totalPrice: Double?=null,



    )

