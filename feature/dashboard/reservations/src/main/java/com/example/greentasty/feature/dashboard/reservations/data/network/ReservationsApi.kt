package com.example.greentasty.feature.dashboard.reservations.data.network

import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.common.pagination.PaginationResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.feature.dashboard.reservations.data.model.TableDto
import com.example.greentasty.feature.dashboard.reservations.data.model.TimeSlotDto
import com.example.greentasty.feature.dashboard.reservations.data.model.UserReservationsResponseModel
import com.example.greentasty.feature.dashboard.reservations.data.model.WaiterReservationDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import org.koin.core.annotation.Single


@Single
class ReservationsApi(
    private val httpClient: HttpClient
) {

    suspend fun fetchUserReservations(
        idToken: String
    ): NetworkResponseModel<List<UserReservationsResponseModel>> {
        return httpClient.get(ApiConstants.USER_RESERVATIONS) {
            bearerAuth(idToken)
        }.body()
    }

    suspend fun fetchWaiterReservations(
        idToken: String,
        date: String,
        timeSlotId: String? = null,
        tableId: String? = null,
        page: Int = 0,
        size: Int = 10
    ): NetworkResponseModel<List<WaiterReservationDto>> {
        return httpClient.get(ApiConstants.WAITER_RESERVATIONS) {
            bearerAuth(idToken)
            parameter("date", date)
            parameter("timeSlotId", timeSlotId)
            parameter("tableId", tableId)
            parameter("page", page)
            parameter("size", size)
        }.body()
    }

    suspend fun getAvailableTimes(
        idToken: String
    ): NetworkResponseModel<List<TimeSlotDto>> {
        return httpClient.get(ApiConstants.RESERVATION_TIMESLOTS) {
            bearerAuth(idToken)
        }.body()
    }

    suspend fun fetchTables(
        locationId: String,
        idToken: String
    ): NetworkResponseModel<List<TableDto>> {
        return httpClient.get(ApiConstants.LOCATION_TABLES.replace("{locationId}", locationId)) {
            bearerAuth(idToken)
        }.body()
    }
}
