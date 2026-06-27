package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class WaiterDetailsResponseDto(
    @SerialName("waiterId")
    val waiterId: String?=null,
    @SerialName("firstName")
    val firstName: String?=null,
    @SerialName("lastName")
    val lastName: String?=null,
    @SerialName("imageUrl")
    val imageUrl: String?=null,
    @SerialName("rating")
    val rating: Double?=null,

)
