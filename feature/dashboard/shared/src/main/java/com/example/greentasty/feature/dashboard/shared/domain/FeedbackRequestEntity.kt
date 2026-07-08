package com.example.greentasty.feature.dashboard.shared.domain

data class FeedbackRequestEntity(
    val feedbacks: List<FeedbackRequestDetailEntity>
)

data class FeedbackRequestDetailEntity(
    val type: FeedbackType,
    val description: String,
    val rating: Double
)
