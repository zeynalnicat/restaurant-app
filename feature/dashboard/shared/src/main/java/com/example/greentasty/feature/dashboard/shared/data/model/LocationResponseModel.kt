package com.example.greentasty.feature.dashboard.shared.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LocationResponseModel(

    @SerialName("id")
    val id: String? = null,
    @SerialName("address")
    val address: String?= null,
    @SerialName("name")
    val name: String?= null,
    @SerialName("description")
    val description: String?= null,
    @SerialName("totalCapacity")
    val totalCapacity: Int?= null,
    @SerialName("averageOccupancy")
    val averageOccupancy: Double?= null,
    @SerialName("imageUrl")
    val imageUrl: String?= null,
    @SerialName("rating")
    val rating: Double?= null,
    @SerialName("createdAt")
    val createdAt: String?= null,


    )

