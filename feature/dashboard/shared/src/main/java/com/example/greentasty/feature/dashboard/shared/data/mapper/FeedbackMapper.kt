package com.example.greentasty.feature.dashboard.shared.data.mapper

import com.example.greentasty.feature.dashboard.shared.data.model.FeedbackDetailResponseDto
import com.example.greentasty.feature.dashboard.shared.data.model.FeedbackTypeDto
import com.example.greentasty.feature.dashboard.shared.data.model.SubmitFeedbackRequestDetailDto
import com.example.greentasty.feature.dashboard.shared.data.model.SubmitFeedbackRequestDto
import com.example.greentasty.feature.dashboard.shared.data.model.WaiterDetailsResponseDto
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestDetailEntity
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestEntity
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackType
import com.example.greentasty.feature.dashboard.shared.domain.WaiterDetailsModel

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

fun FeedbackType.toDto(): FeedbackTypeDto {
    return when (this) {
        FeedbackType.SERVICE_QUALITY -> FeedbackTypeDto.SERVICE_QUALITY
        FeedbackType.CUISINE_EXPERIENCE -> FeedbackTypeDto.CUISINE_EXPERIENCE
    }
}

fun WaiterDetailsResponseDto.toModel(): WaiterDetailsModel {
    return WaiterDetailsModel(
        waiterId = waiterId ?: "",
        firstName = firstName ?: "",
        lastName = lastName ?: "",
        imageUrl = imageUrl ?: "",
        rating = rating ?: 0.0,
    )
}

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
