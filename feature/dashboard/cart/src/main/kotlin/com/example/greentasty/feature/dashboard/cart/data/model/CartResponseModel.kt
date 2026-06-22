package com.example.greentasty.feature.dashboard.cart.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class CartResponseModel(

    @SerialName("notSubmitted")
    val notSubmitted: List<OrdersResponseModel>? = null,

    @SerialName("submitted")
    val submitted: List<OrdersResponseModel>? = null,




    )


