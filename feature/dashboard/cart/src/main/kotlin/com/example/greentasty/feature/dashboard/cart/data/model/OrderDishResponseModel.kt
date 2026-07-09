package com.example.greentasty.feature.dashboard.cart.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class OrderDishResponseModel(

    @SerialName("dishId")
    val dishId: String?=null,
    @SerialName("dishName")
    val dishName: String?=null,
    @SerialName("dishImageUrl")
    val dishImageUrl: String?=null,
    @SerialName("dishPrice")
    val dishPrice: String?=null,
    @SerialName("dishQuantity")
    val dishQuantity: Int?=null

)
