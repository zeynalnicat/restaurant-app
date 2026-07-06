package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.FeedbackDetailResponseDto
import com.example.greentasty.feature.dashboard.reservations.data.model.FeedbackTypeDto
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackType
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterDetailsModel


fun FeedbackDetailResponseDto.toModel(): FeedbackDetailModel {
    return FeedbackDetailModel(
        feedbackId = feedbackId ?: "",
        type = type?.toModel() ?: FeedbackType.SERVICE_QUALITY,
        comment = comment ?: "",
        rating = rating ?: 0.0,
        createdAt = createdAt ?: "",
        waiterDetails = waiterDetails?.toModel() ?: WaiterDetailsModel.EMPTY
    )

}

fun FeedbackTypeDto.toModel(): FeedbackType {
    return when (this) {
        FeedbackTypeDto.SERVICE_QUALITY -> FeedbackType.SERVICE_QUALITY
        FeedbackTypeDto.CUISINE_EXPERIENCE -> FeedbackType.CUISINE_EXPERIENCE
    }
}