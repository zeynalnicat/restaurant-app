package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.Serializable

@Serializable
data class AnonymousFeedbackQrResponseDto(
    val reservationId: String? = null,
    val feedbackUrl: String? = null
)
