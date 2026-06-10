package com.example.greentasty.feature.dashboard.shared.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DishResponseModel(

    @SerialName("dishId")
    val id:String,
    @SerialName("name")
    val name:String,
    @SerialName("price")
    val price:Double,
    @SerialName("weight")
    val weight: Double,
    @SerialName("imageUrl")
    val imageUrl:String,

    @SerialName("locationId")
    val locationId:String
)