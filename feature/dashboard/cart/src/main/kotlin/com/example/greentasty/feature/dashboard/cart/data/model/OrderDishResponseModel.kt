package com.example.greentasty.feature.dashboard.cart.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class OrderDishResponseModel(

    @SerialName("itemId")
    val itemId: String?=null,
    @SerialName("dishId")
    val dishId: String?=null,
    @SerialName("dishName")
    val dishName: String?=null,
    @SerialName("imageUrl")
    val dishImageUrl: String?=null,
    @SerialName("price")
    val dishPrice: String?=null,
    @SerialName("quantity")
    val dishQuantity: Int?=null,
    @SerialName("weight")
    val weight: Double?=null,
    @SerialName("itemStatus")
    val status: String?=null,
    @SerialName("expectedReadyTime")
    val expectedReadyTime: String?=null,

)
