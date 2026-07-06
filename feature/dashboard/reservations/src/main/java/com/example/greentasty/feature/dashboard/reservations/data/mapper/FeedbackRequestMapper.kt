package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.SubmitFeedbackRequestDetailDto
import com.example.greentasty.feature.dashboard.reservations.data.model.SubmitFeedbackRequestDto
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackRequestDetailEntity
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackRequestEntity


fun FeedbackRequestEntity.toDto(): SubmitFeedbackRequestDto {
    val feedbackRequestDetails = feedbacks.map { it.toDto() }
    return SubmitFeedbackRequestDto(feedbacks = feedbackRequestDetails)
}

fun FeedbackRequestDetailEntity.toDto(): SubmitFeedbackRequestDetailDto {
    return SubmitFeedbackRequestDetailDto(
        type = type.toDto(),
        description = description,
        rating = rating
    )
}