package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.FeedbackResponseDto
import com.example.greentasty.feature.dashboard.reservations.data.model.FeedbackTypeDto
import com.example.greentasty.feature.dashboard.reservations.data.model.WaiterDetailsResponseDto
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackModel
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackType
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterDetailsModel


fun FeedbackResponseDto.toModel(): FeedbackModel {
    return FeedbackModel(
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
        FeedbackTypeDto.CUISINE_EXPERIENCE -> FeedbackType.CUISINE_EXPERIENCE
        FeedbackTypeDto.SERVICE_QUALITY -> FeedbackType.SERVICE_QUALITY

    }
}

fun WaiterDetailsResponseDto.toModel(): WaiterDetailsModel {

    return WaiterDetailsModel(
        waiterId = waiterId,
        firstName = firstName,
        lastName = lastName,
        imageUrl = imageUrl
    )


}