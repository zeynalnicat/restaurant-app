package com.example.greentasty.feature.dashboard.shared.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LocationResponseModel(

    @SerialName("id")
    val id: String,
    @SerialName("address")
    val address: String,
    @SerialName("name")
    val name: String,
    @SerialName("description")
    val description: String,
    @SerialName("totalCapacity")
    val totalCapacity: Int,
    @SerialName("averageOccupancy")
    val averageOccupancy: Double,
    @SerialName("imageUrl")
    val imageUrl: String,
    @SerialName("rating")
    val rating: Double,
    @SerialName("createdAt")
    val createdAt: String,


    )

