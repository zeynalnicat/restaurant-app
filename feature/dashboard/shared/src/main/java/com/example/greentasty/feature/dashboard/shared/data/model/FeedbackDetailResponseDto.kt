package com.example.greentasty.feature.dashboard.shared.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FeedbackDetailResponseDto(

    @SerialName("feedbackId")
    val feedbackId: String? = null,
    @SerialName("serviceRating")
    val serviceRating: Double? = null,
    @SerialName("serviceComment")
    val serviceComment: String? = null,
    @SerialName("cuisineRating")
    val cuisineRating: Double? = null,
    @SerialName("cuisineComment")
    val cuisineComment: String? = null,
    @SerialName("createdAt")
    val createdAt: String? = null,
    @SerialName("waiterDetails")
    val waiterDetails: WaiterDetailsResponseDto? = null


)
