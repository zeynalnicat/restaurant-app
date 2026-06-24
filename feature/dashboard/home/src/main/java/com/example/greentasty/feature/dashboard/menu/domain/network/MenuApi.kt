package com.example.greentasty.feature.dashboard.menu.domain.network

import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.common.pagination.PaginationResponseModel
import com.example.greentasty.feature.dashboard.shared.data.model.DishResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.http.ContentType
import io.ktor.http.contentType
import org.koin.core.annotation.Single


@Single
class MenuApi(
    val httpClient: HttpClient
) {

    suspend fun fetchMenuDishes(
        page: Int,
        size: Int
    ): NetworkResponseModel<PaginationResponseModel<DishResponseModel>> {
        return httpClient.get(ApiConstants.POPULAR_DISHES) {
            contentType(ContentType.Application.Json)
            parameter("page", page)
            parameter("size", size)
        }.body()
    }
}