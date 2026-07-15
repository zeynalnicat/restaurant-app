package com.example.greentasty.feature.dashboard.home.data.network

import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.core.network.toResult
import com.example.greentasty.feature.dashboard.shared.data.model.DishResponseModel
import com.example.greentasty.feature.dashboard.shared.data.model.LocationResponseModel
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.koin.core.annotation.Single


@Single
class HomeApi(
    val http: HttpClient
) {

    suspend fun fetchPopularDishes(
    ): NetworkResult<List<DishResponseModel>> {
        val response = http.get(ApiConstants.POPULAR_DISHES) {
            contentType(ContentType.Application.Json)
        }

        return response.toResult()
    }

    suspend fun fetchLocations(
    ): NetworkResult<List<LocationResponseModel>> {
        val response = http.get(ApiConstants.LOCATIONS) {
        }

        return response.toResult()
    }
}
