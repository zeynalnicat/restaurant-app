package com.example.greentasty.feature.dashboard.book_table.data.remote

import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.core.network.toResult
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.AvailableTablesRequest
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.EditReservationRequest
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.LocationDto
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.MakeReservationRequest
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.ReservationResponseDto
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.TableDto
import io.ktor.client.HttpClient
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import org.koin.core.annotation.Single

@Single
class BookTableApi(private val httpClient: HttpClient) {

    suspend fun fetchRestaurantLocations(): NetworkResult<List<LocationDto>> {
        return httpClient.get(ApiConstants.LOCATION_SELECT_OPTIONS).toResult()
    }

    suspend fun searchAvailableTables(request: AvailableTablesRequest): NetworkResult<List<TableDto>> {
        return httpClient.get(ApiConstants.SEARCH_TABLES) {
            parameter("locationId", request.locationId)
            parameter("date", request.date)
            parameter("time", request.time)
            parameter("guests", request.guests)
        }.toResult()
    }

    suspend fun makeReservation(request: MakeReservationRequest): NetworkResult<ReservationResponseDto> {
        return httpClient.post(ApiConstants.MAKE_RESERVATION) {
            setBody(request)
        }.toResult()
    }

    suspend fun cancelReservation(reservationId: String): NetworkResult<Unit> {
        return httpClient.delete(ApiConstants.RESERVATION_MODIFY.replace("{id}", reservationId))
            .toResult()
    }

    suspend fun editReservation(
        reservationId: String,
        request: EditReservationRequest
    ): NetworkResult<ReservationResponseDto> {
        return httpClient.put(ApiConstants.RESERVATION_MODIFY.replace("{id}", reservationId)) {
            setBody(request)
        }.toResult()
    }
}