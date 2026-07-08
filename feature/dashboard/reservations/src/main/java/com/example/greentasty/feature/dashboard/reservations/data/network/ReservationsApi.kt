package com.example.greentasty.feature.dashboard.reservations.data.network

import com.example.greentasty.core.common.ApiResult
import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.feature.dashboard.reservations.data.model.AnonymousFeedbackQrResponseDto
import com.example.greentasty.feature.dashboard.reservations.data.model.CreateReservationRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.model.CustomerDto
import com.example.greentasty.feature.dashboard.reservations.data.model.EditReservationRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.model.FeedbackDetailResponseDto
import com.example.greentasty.feature.dashboard.reservations.data.model.SubmitFeedbackRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.model.TableDto
import com.example.greentasty.feature.dashboard.reservations.data.model.TimeSlotDto
import com.example.greentasty.feature.dashboard.reservations.data.model.UserReservationsResponseModel
import com.example.greentasty.feature.dashboard.reservations.data.model.WaiterDetailsResponseDto
import com.example.greentasty.feature.dashboard.reservations.data.model.WaiterReservationDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import org.koin.core.annotation.Single


@Single
class ReservationsApi(
    private val httpClient: HttpClient
) {

    suspend fun fetchUserReservations(
    ): NetworkResponseModel<List<UserReservationsResponseModel>> {
        return httpClient.get(ApiConstants.USER_RESERVATIONS).body()
    }

    suspend fun fetchWaiterReservations(
        date: String,
        timeSlotId: String? = null,
        tableId: String? = null,
        page: Int = 0,
        size: Int = 10
    ): NetworkResponseModel<List<WaiterReservationDto>> {
        return httpClient.get(ApiConstants.WAITER_RESERVATIONS) {
            parameter("date", date)
            parameter("timeSlotId", timeSlotId)
            parameter("tableId", tableId)
            parameter("page", page)
            parameter("size", size)
        }.body()
    }

    suspend fun getAvailableTimes(
    ): NetworkResponseModel<List<TimeSlotDto>> {
        return httpClient.get(ApiConstants.RESERVATION_TIMESLOTS).body()
    }

    suspend fun fetchTables(
        locationId: String,
    ): NetworkResponseModel<List<TableDto>> {
        return httpClient.get(ApiConstants.LOCATION_TABLES.replace("{locationId}", locationId))
            .body()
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
    ): NetworkResponseModel<List<FeedbackDetailResponseDto>> {
        return httpClient.get(
            ApiConstants.RESERVATION_FEEDBACK.replace(
                "{id}",
                reservationId
            )
        ).body()
    }

    suspend fun searchCustomers(
        query: String,
    ): NetworkResponseModel<List<CustomerDto>> {
        return httpClient.get(ApiConstants.CUSTOMER_SEARCH) {
            parameter("search", query)
        }.body()
    }

    suspend fun createReservation(
        request: CreateReservationRequestDto,
    ): NetworkResponseModel<WaiterReservationDto> {
        return httpClient.post(ApiConstants.WAITER_RESERVATIONS) {
            setBody(request)
        }.body()
    }

    suspend fun generateAnonymousFeedbackQr(
        reservationId: String
    ): NetworkResponseModel<AnonymousFeedbackQrResponseDto> {
        return httpClient.post(
            ApiConstants.GENERATE_ANONYMOUS_FEEDBACK_QR.replace("{id}", reservationId)
        ).body()
    }

    suspend fun cancelReservation(
        reservationId: String
    ): NetworkResponseModel<Unit> {
        return httpClient.delete(
            ApiConstants.RESERVATION_MODIFY.replace("{id}", reservationId)
        ).body()

    }

    suspend fun editReservation(
        reservationId: String,
        request: EditReservationRequestDto,
    ): NetworkResponseModel<UserReservationsResponseModel> {
        return httpClient.put(
            ApiConstants.RESERVATION_MODIFY.replace("{id}", reservationId)
        ) {
            setBody(request)
        }.body()

    }

}
