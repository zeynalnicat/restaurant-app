package com.example.greentasty.feature.dashboard.shared.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DishResponseModel(

    @SerialName("dishId")
    val id:String? = null,
    @SerialName("name")
    val name:String? = null,
    @SerialName("price")
    val price:Double? = null,
    @SerialName("weight")
    val weight: Double? = null,
    @SerialName("imageUrl")
    val imageUrl:String? = null,

    @SerialName("locationId")
    val locationId:String?= null,
    @SerialName("category")
    val category:String? = null,
    @SerialName("state")
    val state:String? = null,

)