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
    val imageUrl: String?=null,
    @SerialName("price")
    val price: Double?=null,
    @SerialName("weight")
    val weight: Double?=null,
    @SerialName("quantity")
    val quantity: Int?=null,
    @SerialName("itemStatus")
    val itemStatus: String? = null,
    @SerialName("expectedReadyTime")
    val expectedReadyTime: String? = null

)
