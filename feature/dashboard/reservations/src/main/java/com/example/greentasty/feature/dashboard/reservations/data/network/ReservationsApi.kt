package com.example.greentasty.feature.dashboard.reservations.data.network

import com.example.greentasty.core.common.ApiResult
import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.feature.dashboard.reservations.data.model.FeedbackDetailResponseDto
import com.example.greentasty.feature.dashboard.reservations.data.model.ReservationsResponseModel
import com.example.greentasty.feature.dashboard.reservations.data.model.SubmitFeedbackRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.model.WaiterDetailsResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import org.koin.core.annotation.Single


@Single
class ReservationsApi(
    private val httpClient: HttpClient
) {

    suspend fun fetchReservations(
    ): NetworkResponseModel<List<ReservationsResponseModel>> {

        return httpClient.get("https://14hmujl0v1.execute-api.eu-west-1.amazonaws.com/api/bookings/my-reservations") {
        }.body()
    }

    suspend fun fetchFeedbackDetails(reservationId: String): NetworkResponseModel<WaiterDetailsResponseDto> {
        return httpClient.get(
            ApiConstants.RESERVATIONS_WAITER_DETAIL.replace(
                "{id}",
                reservationId
            )
        ).body()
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
            setBody(
                submitFeedbackRequestDto
            )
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
            setBody(
                submitFeedbackRequestDto
            )


        }

        return ApiResult(
            body = response.body(),
            statusCode = response.status.value
        )
    }

        suspend fun getFeedback(
            reservationId: String
        ): NetworkResponseModel<FeedbackDetailResponseDto> {
            return httpClient.get(
                ApiConstants.RESERVATION_FEEDBACK.replace(
                    "{id}",
                    reservationId
                )
            ).body()

        }
    }