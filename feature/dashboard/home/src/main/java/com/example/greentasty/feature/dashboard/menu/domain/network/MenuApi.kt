package com.example.greentasty.feature.dashboard.menu.domain.network

import com.example.greentasty.core.common.ApiResult
import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.common.pagination.PaginationResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.feature.dashboard.menu.data.model.DishSortTypeDto
import com.example.greentasty.feature.dashboard.menu.data.model.DishTypeDto
import com.example.greentasty.feature.dashboard.menu.data.model.PreOrderRequestModel
import com.example.greentasty.feature.dashboard.shared.data.model.DishDetailsResponseModel
import com.example.greentasty.feature.dashboard.shared.data.model.DishResponseModel
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.koin.core.annotation.Single


@Single
class MenuApi(
    val httpClient: HttpClient
) {

    suspend fun fetchMenuDishes(
        dishType: DishTypeDto,
        locationId: String,
        dishSortType: DishSortTypeDto,
        page: Int,
        size: Int
    ): NetworkResponseModel<PaginationResponseModel<DishResponseModel>> {
        return httpClient.get(ApiConstants.DISHES) {
            parameter("locationId", locationId)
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

    suspend fun preOrderDish(
        reservationId: String,
        dishId: String,
        quantity: Int
    ): ApiResult<NetworkResponseModel<Unit>> {
        val response = httpClient.post(
            ApiConstants.MENU_PRE_ORDER_DISH.replace(
                "{reservationId}",
                reservationId
            )
        ) {
            setBody(
                PreOrderRequestModel(
                    dishId = dishId,
                    quantity = quantity
                )
            )
        }

        return ApiResult(response.status.value, response.body())
    }

}