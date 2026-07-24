package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DishSearchResponseModel(
    @SerialName("dishId")
    val dishId: String?=null,
    @SerialName("name")
    val name:String? = null,
    @SerialName("description")
    val description:String? = null,
    @SerialName("imageUrl")
    val imageUrl:String? = null,
    @SerialName("price")
    val price: Double? = null


)

