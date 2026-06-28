package com.example.greentasty.feature.dashboard.reservations.domain.model

data class FeedbackDetailModel(
    val feedbackId: String,
    val type: FeedbackType,
    val comment: String,
    val rating: Double,
    val createdAt: String,
    val waiterDetails: WaiterDetailsModel
)
