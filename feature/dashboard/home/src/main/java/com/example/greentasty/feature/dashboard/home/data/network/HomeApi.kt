package com.example.greentasty.feature.dashboard.home.data.network

import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.common.pagination.PaginationResponseModel
import com.example.greentasty.feature.dashboard.shared.data.model.DishResponseModel
import com.example.greentasty.feature.dashboard.shared.data.model.LocationResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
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
    ): NetworkResponseModel<PaginationResponseModel<DishResponseModel>> {
        return http.get(ApiConstants.POPULAR_DISHES){
            contentType(ContentType.Application.Json)
            parameter("page", page)
            parameter("size", size)
        }.body()
    }

    suspend fun fetchLocations(
    ): NetworkResponseModel<List<LocationResponseModel>> {
        return http.get(ApiConstants.LOCATIONS){
        }.body()
    }
}
