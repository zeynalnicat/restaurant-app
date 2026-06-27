package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class WaiterDetailsResponseDto(
    @SerialName("waiterId")
    val waiterId: String,
    @SerialName("firstName")
    val firstName: String,
    @SerialName("lastName")
    val lastName: String,
    @SerialName("imageUrl")
    val imageUrl: String,
)
