package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.FeedbackDetailResponseDto
import com.example.greentasty.feature.dashboard.reservations.data.model.FeedbackTypeDto
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackType


fun FeedbackDetailResponseDto.toModel(): FeedbackDetailModel {
    return FeedbackDetailModel(
        feedbackId = feedbackId,
        type = type.toModel(),
        comment = comment,
        rating = rating,
        createdAt = createdAt,
        waiterDetails = waiterDetails.toModel()
    )

}

fun FeedbackTypeDto.toModel(): FeedbackType {
    return when (this) {
        FeedbackTypeDto.SERVICE_QUALITY -> FeedbackType.SERVICE_QUALITY
        FeedbackTypeDto.CUISINE_EXPERIENCE -> FeedbackType.CUISINE_EXPERIENCE
    }
}