package com.example.greentasty.feature.dashboard.reservations.domain.model

data class FeedbackRequestEntity(
    val feedbacks: List<FeedbackRequestDetailEntity>
)

data class FeedbackRequestDetailEntity(
    val type: FeedbackType,
    val description: String,
    val rating: Double
)
