package com.example.greentasty.feature.dashboard.menu.domain.network

import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.common.pagination.PaginationResponseModel
import com.example.greentasty.feature.dashboard.menu.data.model.DishSortTypeDto
import com.example.greentasty.feature.dashboard.menu.data.model.DishTypeDto
import com.example.greentasty.feature.dashboard.shared.data.model.DishDetailsResponseModel
import com.example.greentasty.feature.dashboard.shared.data.model.DishResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.bearerAuth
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
        idToken: String,
        dishType: DishTypeDto,
        dishSortType: DishSortTypeDto,
        page: Int,
        size: Int
    ): NetworkResponseModel<PaginationResponseModel<DishResponseModel>> {
        return httpClient.get(ApiConstants.DISHES) {
            bearerAuth(idToken)
            parameter("category", dishType)
            parameter("sortBy", dishSortType)
            parameter("page", page)
            parameter("size", size)
        }.body()
    }

    suspend fun fetchMenuDishesForVisitor(
        page: Int,
        size: Int
    ): NetworkResponseModel<PaginationResponseModel<DishResponseModel>> {
        return httpClient.get(ApiConstants.DISH_VISITOR) {
            parameter("page", page)
            parameter("size", size)
        }.body()
    }

    suspend fun fetchDishDetail(
        id: String
    ): NetworkResponseModel<DishDetailsResponseModel> {
        return httpClient.get(ApiConstants.DISH_DETAIL.replace("{dishId}", id)) {
        }.body()
    }

}