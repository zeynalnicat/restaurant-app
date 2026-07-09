package com.example.greentasty.feature.dashboard.location.data.network

import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.common.pagination.PaginationResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.core.network.toResult
import com.example.greentasty.feature.dashboard.location.data.model.LocationDetailResponseModel
import com.example.greentasty.feature.dashboard.location.data.model.ReviewType
import com.example.greentasty.feature.dashboard.location.data.model.SortType
import com.example.greentasty.feature.dashboard.shared.data.model.DishResponseModel
import com.example.greentasty.feature.dashboard.shared.data.model.ReviewResponseModel
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import org.koin.core.annotation.Single


@Single
class LocationApi(
    val httpClient: HttpClient
) {


    suspend fun getLocationDetail(locationId: String): NetworkResult<LocationDetailResponseModel> {
        val response =
            httpClient.get(ApiConstants.LOCATION_DETAIL.replace("{locationId}", locationId))
        return response.toResult()
    }

    suspend fun getSpecialtyDishes(
        locationId: String,
    ): NetworkResult<List<DishResponseModel>> {
        val response =
            httpClient.get(ApiConstants.SPECIALTY_DISHES.replace("{locationId}", locationId))

        return response.toResult()
    }

    suspend fun getReviews(
        locationId: String,
        type: ReviewType,
        page: Int,
        size: Int,
        sortBy: SortType,
    ): NetworkResult<PaginationResponseModel<ReviewResponseModel>> {
        val response =
            httpClient.get(ApiConstants.LOCATION_FEEDBACKS.replace("{locationId}", locationId)) {
                parameter("type", type)
                parameter("page", page)
                parameter("size", size)
                parameter("sort", sortBy.value)
            }

        return response.toResult()

    }
}


