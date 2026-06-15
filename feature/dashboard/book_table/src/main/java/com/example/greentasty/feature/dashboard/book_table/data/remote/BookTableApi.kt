package com.example.greentasty.feature.dashboard.book_table.data.remote

import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.database.TokenStorage
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.AvailableTablesRequest
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.LocationDto
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.MakeReservationRequest
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.ReservationResponseDto
import com.example.greentasty.feature.dashboard.book_table.data.remote.model.TableDto
import constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.bearerAuth
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.koin.core.annotation.Single

@Single
class BookTableApi(private val httpClient: HttpClient, private val tokenStorage: TokenStorage) {

    suspend fun fetchRestaurantLocations(): NetworkResponseModel<List<LocationDto>> {
        return httpClient.get(ApiConstants.LOCATION_SELECT_OPTIONS).body()
    }

    suspend fun searchAvailableTables(request: AvailableTablesRequest): NetworkResponseModel<List<TableDto>> {
        return httpClient.get(ApiConstants.SEARCH_TABLES) {
            bearerAuth(tokenStorage.getIdToken() ?: "") // TODO: HANDLE IN NETWORK MODULE AUTO
            parameter("locationId", request.locationId)
            parameter("date", request.date)
            parameter("time", request.time)
            parameter("guests", request.guests)
        }.body()
    }

    suspend fun makeReservation(request: MakeReservationRequest): NetworkResponseModel<ReservationResponseDto> {
        return httpClient.post(ApiConstants.MAKE_RESERVATION) {
            bearerAuth(tokenStorage.getIdToken() ?: "")
            setBody(request)
        }.body()
    }
}