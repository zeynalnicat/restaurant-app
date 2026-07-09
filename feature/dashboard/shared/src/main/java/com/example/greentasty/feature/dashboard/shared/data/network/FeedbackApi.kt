package com.example.greentasty.feature.dashboard.shared.data.network

import com.example.greentasty.core.common.ApiResult
import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.feature.dashboard.shared.data.model.FeedbackDetailResponseDto
import com.example.greentasty.feature.dashboard.shared.data.model.SubmitAnonymousFeedbackResponseDto
import com.example.greentasty.feature.dashboard.shared.data.model.SubmitFeedbackRequestDto
import com.example.greentasty.feature.dashboard.shared.data.model.WaiterDetailsResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.client.request.parameter
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.koin.core.annotation.Single

@Single
class FeedbackApi(
    private val httpClient: HttpClient
) {

    suspend fun fetchFeedbackDetails(reservationId: String): WaiterDetailsResponseDto? {
        val response: NetworkResponseModel<WaiterDetailsResponseDto> = httpClient.get(
            ApiConstants.RESERVATIONS_WAITER_DETAIL.replace(
                "{id}",
                reservationId
            )
        ).body()
        return response.data
    }

    suspend fun submitFeedback(
        reservationId: String,
        submitFeedbackRequestDto: SubmitFeedbackRequestDto
    ): ApiResult<NetworkResponseModel<Unit>> {
        val response = httpClient.post(
            ApiConstants.RESERVATION_FEEDBACK.replace(
                "{id}",
                reservationId
            )
        ) {
            contentType(ContentType.Application.Json)
            setBody(submitFeedbackRequestDto)
        }

        return ApiResult(
            body = response.body(),
            statusCode = response.status.value
        )
    }

    suspend fun updateFeedback(
        reservationId: String,
        submitFeedbackRequestDto: SubmitFeedbackRequestDto
    ): ApiResult<NetworkResponseModel<Unit>> {
        val response = httpClient.put(
            ApiConstants.RESERVATION_FEEDBACK.replace(
                "{id}",
                reservationId
            )
        ) {
            contentType(ContentType.Application.Json)
            setBody(submitFeedbackRequestDto)
        }

        return ApiResult(
            body = response.body(),
            statusCode = response.status.value
        )
    }

    suspend fun getFeedback(
        reservationId: String
    ): List<FeedbackDetailResponseDto>? {
        val response: NetworkResponseModel<List<FeedbackDetailResponseDto>> = httpClient.get(
            ApiConstants.RESERVATION_FEEDBACK.replace(
                "{id}",
                reservationId
            )
        ).body()
        return response.data
    }

    suspend fun submitAnonymousFeedback(
        reservationId: String,
        token: String,
        submitFeedbackRequestDto: SubmitFeedbackRequestDto
    ): ApiResult<NetworkResponseModel<SubmitAnonymousFeedbackResponseDto>> {
        val response = httpClient.post(
            ApiConstants.SUBMIT_ANONYMOUS_FEEDBACK_QR.replace("{id}", reservationId)
        ) {
            contentType(ContentType.Application.Json)
            parameter("token", token)
            setBody(submitFeedbackRequestDto)
        }

        return ApiResult(
            body = response.body(),
            statusCode = response.status.value
        )
    }
}
