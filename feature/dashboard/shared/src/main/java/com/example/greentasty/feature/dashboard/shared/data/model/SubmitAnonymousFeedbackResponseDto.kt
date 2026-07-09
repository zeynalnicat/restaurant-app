package com.example.greentasty.feature.dashboard.shared.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SubmitAnonymousFeedbackResponseDto(
    @SerialName("redirectUrl")
    val redirectUrl: String? = null,
)
