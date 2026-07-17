package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OrderItemDto(
    @SerialName("itemId")
    val itemId: String?=null,
    @SerialName("dishId")
    val dishId: String?=null,
    @SerialName("quantity")
    val quantity: Int?=null,
    @SerialName("price")
    val price: Double?=null,
    @SerialName("imageUrl")
    val imageUrl: String?=null,
    @SerialName("dishName")
    val name: String?=null,
)

