package com.example.greentasty.feature.dashboard.shared.data.network

import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.core.network.toResult
import com.example.greentasty.feature.dashboard.shared.data.model.FeedbackDetailResponseDto
import com.example.greentasty.feature.dashboard.shared.data.model.SubmitAnonymousFeedbackResponseDto
import com.example.greentasty.feature.dashboard.shared.data.model.SubmitFeedbackRequestDto
import com.example.greentasty.feature.dashboard.shared.data.model.WaiterDetailsResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import org.koin.core.annotation.Single

@Single
class FeedbackApi(
    private val httpClient: HttpClient
) {

    suspend fun fetchFeedbackDetails(reservationId: String): NetworkResult<WaiterDetailsResponseDto> {
        return httpClient.get(
            ApiConstants.RESERVATIONS_WAITER_DETAIL.replace(
                "{id}",
                reservationId
            )
        ).toResult()
    }

    suspend fun submitFeedback(
        submitFeedbackRequestDto: SubmitFeedbackRequestDto
    ): NetworkResult<Unit> {
        return httpClient.post(
            ApiConstants.RESERVATION_FEEDBACK
        ) {
            setBody(submitFeedbackRequestDto)
        }.toResult()


    }

    suspend fun updateFeedback(
        submitFeedbackRequestDto: SubmitFeedbackRequestDto
    ): NetworkResult<Unit> {
        return httpClient.put(
            ApiConstants.RESERVATION_FEEDBACK
        ) {
            setBody(submitFeedbackRequestDto)
        }.toResult()


    }

    suspend fun getFeedback(
        reservationId: String
    ): NetworkResult<FeedbackDetailResponseDto> {
        return httpClient.get(
            ApiConstants.RESERVATION_FEEDBACK
        ) {
            parameter("reservationId", reservationId)
        }.toResult()
    }

    suspend fun submitAnonymousFeedback(
        reservationId: String,
        token: String,
        submitFeedbackRequestDto: SubmitFeedbackRequestDto
    ): NetworkResult<SubmitAnonymousFeedbackResponseDto> {
        return httpClient.post(
            ApiConstants.SUBMIT_ANONYMOUS_FEEDBACK_QR.replace("{id}", reservationId)
        ) {
            parameter("token", token)
            setBody(submitFeedbackRequestDto)
        }.toResult()


    }
}
