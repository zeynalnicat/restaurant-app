package com.example.greentasty.feature.dashboard.cart.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class CartResponseModel(

    @SerialName("content")
    val content: List<OrdersResponseModel>? = null,

    )



