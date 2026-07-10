package com.example.greentasty.feature.dashboard.shared.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class SubmitFeedbackRequestDto(

    @SerialName("reservationId")
    val reservationId: String,
    @SerialName("serviceRating")
    val serviceRating: Double,
    @SerialName("serviceComment")
    val serviceComment: String,
    @SerialName("cuisineRating")
    val cuisineRating: Double,
    @SerialName("cuisineComment")
    val cuisineComment: String,

)

