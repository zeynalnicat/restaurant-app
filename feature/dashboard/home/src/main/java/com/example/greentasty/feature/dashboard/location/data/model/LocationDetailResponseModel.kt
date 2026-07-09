package com.example.greentasty.feature.dashboard.location.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class LocationDetailResponseModel(
    @SerialName("id")
    val id: String? = null,
    @SerialName("address")
    val address: String?=null,
    @SerialName("name")
    val name: String?=null,
    @SerialName("restaurantName")
    val restaurantName: String?=null,
    @SerialName("totalCapacity")
    val totalCapacity: Int?=null,
    @SerialName("description")
    val description: String?=null,
    @SerialName("overallRating")
    val overallRating: Double?=null,
    @SerialName("averageOccupancy")
    val averageOccupancy: Double?=null,
    @SerialName("imageUrl")
    val imageUrl: String? = null
) {

}

