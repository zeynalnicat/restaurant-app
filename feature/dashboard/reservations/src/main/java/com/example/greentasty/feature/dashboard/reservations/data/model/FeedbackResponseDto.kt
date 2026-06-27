package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class FeedbackResponseDto(

    @SerialName("feedbackId")
    val feedbackId: String,
    @SerialName("type")
    val type: FeedbackTypeDto,
    @SerialName("comment")
    val comment: String,
    @SerialName("rating")
    val rating: Double,
    @SerialName("createdAt")
    val createdAt: String,
    @SerialName("waiterDetails")
    val waiterDetails: WaiterDetailsResponseDto,


    )




@Serializable
enum class FeedbackTypeDto {
    @SerialName("SERVICE_QUALITY")
    SERVICE_QUALITY,
    @SerialName("CUISINE_EXPERIENCE")
    CUISINE_EXPERIENCE,

}
