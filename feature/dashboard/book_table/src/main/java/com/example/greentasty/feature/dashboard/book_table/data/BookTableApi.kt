package com.example.greentasty.feature.dashboard.book_table.data

import com.example.greentasty.core.common.NetworkResponseModel
import constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import org.koin.core.annotation.Single

@Single
class BookTableApi(private val httpClient: HttpClient) {

    suspend fun fetchRestaurantLocations(): NetworkResponseModel<List<LocationDto>> {
        return httpClient.get(ApiConstants.LOCATION_SELECT_OPTIONS).body()
    }
}