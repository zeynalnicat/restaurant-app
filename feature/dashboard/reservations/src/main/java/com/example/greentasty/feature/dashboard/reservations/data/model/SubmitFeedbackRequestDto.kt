package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class SubmitFeedbackRequestDto(

    @SerialName("type")
    val type: FeedbackTypeDto,
    @SerialName("description")
    val description: String,
    @SerialName("rating")
    val rating: Double,
)
