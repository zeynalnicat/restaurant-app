package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FeedbackDetailResponseDto(

    @SerialName("feedbackId")
    val feedbackId: String? = null,
    @SerialName("type")
    val type: FeedbackTypeDto? = null,
    @SerialName("comment")
    val comment: String? = null,
    @SerialName("rating")
    val rating: Double? = null,
    @SerialName("createdAt")
    val createdAt: String? = null,
    @SerialName("waiterDetails")
    val waiterDetails: WaiterDetailsResponseDto? = null


)

