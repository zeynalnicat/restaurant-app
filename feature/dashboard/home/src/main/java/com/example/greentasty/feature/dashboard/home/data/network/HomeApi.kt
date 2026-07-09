package com.example.greentasty.feature.dashboard.home.data.network

import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.common.pagination.PaginationResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.core.network.toResult
import com.example.greentasty.feature.dashboard.shared.data.model.DishResponseModel
import com.example.greentasty.feature.dashboard.shared.data.model.LocationResponseModel
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.koin.core.annotation.Single


@Single
class HomeApi(
    val http: HttpClient
) {

    suspend fun fetchPopularDishes(
        page: Int,
        size: Int
    ): NetworkResult<PaginationResponseModel<DishResponseModel>> {
        val response = http.get(ApiConstants.POPULAR_DISHES) {
            contentType(ContentType.Application.Json)
            parameter("page", page)
            parameter("size", size)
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
