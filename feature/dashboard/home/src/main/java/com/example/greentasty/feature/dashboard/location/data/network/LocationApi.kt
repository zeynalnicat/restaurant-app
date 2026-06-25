package com.example.greentasty.feature.dashboard.location.data.network

import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.common.pagination.PaginationResponseModel
import com.example.greentasty.feature.dashboard.location.data.model.LocationDetailResponseModel
import com.example.greentasty.feature.dashboard.location.data.model.ReviewType
import com.example.greentasty.feature.dashboard.location.data.model.SortType
import com.example.greentasty.feature.dashboard.shared.data.model.DishResponseModel
import com.example.greentasty.feature.dashboard.shared.data.model.ReviewResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import org.koin.core.annotation.Single


@Single
class LocationApi(
    val httpClient: HttpClient
) {


    suspend fun getLocationDetail(locationId: String): NetworkResponseModel<LocationDetailResponseModel> {
        return httpClient.get(ApiConstants.LOCATION_DETAIL.replace("{locationId}", locationId))
            .body()
    }

    suspend fun getSpecialtyDishes(
        locationId: String,
        page: Int,
        size: Int
    ): NetworkResponseModel<PaginationResponseModel<DishResponseModel>> {
        return httpClient.get(ApiConstants.SPECIALTY_DISHES.replace("{locationId}", locationId)) {
            parameter("page", page)
            parameter("size", size)
        }

            .body()
    }

    suspend fun getReviews(
        locationId: String,
        type: ReviewType,
        page: Int,
        size: Int,
        sortBy: SortType,
    ): NetworkResponseModel<PaginationResponseModel<ReviewResponseModel>> {
        return httpClient.get(ApiConstants.LOCATION_FEEDBACKS.replace("{locationId}", locationId)) {
            parameter("type", type)
            parameter("page", page)
            parameter("size", size)
            parameter("sortBy", sortBy)
        }.body()

    }
}


