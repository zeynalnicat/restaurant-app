package com.example.greentasty.feature.dashboard.shared.domain

data class FeedbackDetailModel(
    val feedbackId: String,
    val serviceRating: Double,
    val serviceComment: String,
    val cuisineRating: Double,
    val cuisineComment: String,
    val createdAt: String,
    val waiterDetails: WaiterDetailsModel
)
