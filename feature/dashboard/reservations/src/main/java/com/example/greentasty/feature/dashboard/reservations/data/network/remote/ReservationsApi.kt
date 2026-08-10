package com.example.greentasty.feature.dashboard.reservations.data.network.remote

import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.core.network.toResult
import com.example.greentasty.feature.dashboard.reservations.data.model.AnonymousFeedbackQrResponseDto
import com.example.greentasty.feature.dashboard.reservations.data.model.CreateOrderRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.model.CreateReservationRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.model.CustomerDto
import com.example.greentasty.feature.dashboard.reservations.data.model.DishSearchResponseModel
import com.example.greentasty.feature.dashboard.reservations.data.model.EditReservationRequestDto
import com.example.greentasty.feature.dashboard.reservations.data.model.ReservationOrderResponseDto
import com.example.greentasty.feature.dashboard.reservations.data.model.TableDto
import com.example.greentasty.feature.dashboard.reservations.data.model.TimeSlotDto
import com.example.greentasty.feature.dashboard.reservations.data.model.UserReservationsResponseModel
import com.example.greentasty.feature.dashboard.reservations.data.model.WaiterReservationDto
import io.ktor.client.HttpClient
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

    suspend fun fetchUserReservations(): NetworkResult<List<UserReservationsResponseModel>> {
        return httpClient.get(ApiConstants.USER_RESERVATIONS).toResult()
    }

    suspend fun fetchWaiterReservations(
        date: String,
        timeSlotId: String? = null,
        tableId: String? = null,
        page: Int = 0,
        size: Int = 10
    ): NetworkResult<List<WaiterReservationDto>> {
        return httpClient.get(ApiConstants.WAITER_RESERVATIONS) {
            parameter("date", date)
            parameter("timeSlotId", timeSlotId)
            parameter("tableId", tableId)
            parameter("page", page)
            parameter("size", size)
        }.toResult()
    }

    suspend fun getAvailableTimes(): NetworkResult<List<TimeSlotDto>> {
        return httpClient.get(ApiConstants.RESERVATION_TIMESLOTS).toResult()
    }

    suspend fun fetchTables(locationId: String): NetworkResult<List<TableDto>> {
        return httpClient.get(ApiConstants.LOCATION_TABLES.replace("{locationId}", locationId))
            .toResult()
    }

    suspend fun searchCustomers(query: String): NetworkResult<List<CustomerDto>> {
        return httpClient.get(ApiConstants.CUSTOMER_SEARCH) {
            parameter("search", query)
        }.toResult()
    }

    suspend fun createReservation(
        request: CreateReservationRequestDto,
    ): NetworkResult<WaiterReservationDto> {
        return httpClient.post(ApiConstants.WAITER_RESERVATIONS) {
            setBody(request)
        }.toResult()
    }

    suspend fun generateAnonymousFeedbackQr(
        reservationId: String
    ): NetworkResult<AnonymousFeedbackQrResponseDto> {
        return httpClient.post(ApiConstants.GENERATE_ANONYMOUS_FEEDBACK_QR) {
            parameter("reservationId", reservationId)
        }.toResult()
    }

    suspend fun cancelReservation(
        reservationId: String
    ): NetworkResult<Unit> {
        return httpClient.delete(
            ApiConstants.RESERVATION_DELETE.replace("{id}", reservationId)
        ).toResult()

    }

    suspend fun editReservation(
        reservationId: String,
        request: EditReservationRequestDto,
    ): NetworkResult<UserReservationsResponseModel> {
        return httpClient.put(
            ApiConstants.RESERVATION_MODIFY.replace("{id}", reservationId)
        ) {
            setBody(request)
        }.toResult()

    }

    suspend fun createOrder(
        reservationId: String,
        request: CreateOrderRequestDto,
    ): NetworkResult<Unit> {
        return httpClient.post(
            ApiConstants.ORDERS
        ) {
            parameter("reservationId", reservationId)
            setBody(request)
        }.toResult()
    }

    suspend fun searchDish(
        locationId: String,
        query: String
    ): NetworkResult<List<DishSearchResponseModel>> {
        return httpClient.get(ApiConstants.SEARCH_DISH) {
            parameter("locationId", locationId)
            parameter("search", query)
        }.toResult()
    }

    suspend fun getReservationOrder(
        reservationId: String
    ): NetworkResult<ReservationOrderResponseDto> {
        return httpClient.get(ApiConstants.ORDERS) {
            parameter("reservationId", reservationId)
        }.toResult()
    }

    suspend fun updateOrder(
        reservationId: String,
        request: CreateOrderRequestDto,
    ): NetworkResult<Unit> {
        return httpClient.put(
            ApiConstants.ORDERS
        ) {
            parameter("reservationId", reservationId)
            setBody(request)
        }.toResult()
    }
}