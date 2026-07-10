package com.example.greentasty.feature.dashboard.shared.domain

data class FeedbackRequestEntity(
    val reservationId:String,
    val serviceRating: Double,
    val serviceComment: String,
    val cuisineRating: Double,
    val cuisineComment: String,

)

