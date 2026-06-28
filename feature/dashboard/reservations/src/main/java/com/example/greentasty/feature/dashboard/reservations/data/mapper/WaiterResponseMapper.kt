package com.example.greentasty.feature.dashboard.reservations.data.mapper

import com.example.greentasty.feature.dashboard.reservations.data.model.FeedbackTypeDto
import com.example.greentasty.feature.dashboard.reservations.data.model.WaiterDetailsResponseDto
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackType
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterDetailsModel


fun WaiterDetailsResponseDto.toModel(): WaiterDetailsModel {

    return WaiterDetailsModel(
        waiterId = waiterId ?: "",
        firstName = firstName ?: "",
        lastName = lastName ?: "",
        imageUrl = imageUrl ?: "",
        rating = rating ?: 0.0,
    )


}

fun FeedbackType.toDto(): FeedbackTypeDto {
    return when (this) {
        FeedbackType.SERVICE_QUALITY -> FeedbackTypeDto.SERVICE_QUALITY
        FeedbackType.CUISINE_EXPERIENCE -> FeedbackTypeDto.CUISINE_EXPERIENCE

    }

}