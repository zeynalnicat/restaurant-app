package com.example.greentasty.feature.dashboard.reservations.data.network

import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.feature.dashboard.reservations.data.model.FeedbackResponseDto
import com.example.greentasty.feature.dashboard.reservations.data.model.ReservationsResponseModel
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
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

    suspend fun fetchFeedbackDetails(reservationId: String): NetworkResponseModel<FeedbackResponseDto> {
        return httpClient.get(
            ApiConstants.RESERVATIONS_FEEDBACK_DETAIL.replace(
                "{id}",
                reservationId
            )
        ).body()
    }
}