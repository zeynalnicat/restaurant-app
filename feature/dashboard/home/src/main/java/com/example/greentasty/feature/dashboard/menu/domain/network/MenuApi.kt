package com.example.greentasty.feature.dashboard.menu.domain.network

import com.example.greentasty.core.common.ApiResponseWrapper
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.common.pagination.PaginationResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.core.network.toResult
import com.example.greentasty.feature.dashboard.menu.data.model.DishSortTypeDto
import com.example.greentasty.feature.dashboard.menu.data.model.DishTypeDto
import com.example.greentasty.feature.dashboard.menu.data.model.PreOrderRequestModel
import com.example.greentasty.feature.dashboard.shared.data.model.DishDetailsResponseModel
import com.example.greentasty.feature.dashboard.shared.data.model.DishResponseModel
import io.ktor.client.HttpClient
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
    ): NetworkResult<PaginationResponseModel<DishResponseModel>> {
        val response = httpClient.get(ApiConstants.DISHES) {
            parameter("locationId", locationId)
            parameter("dishType", dishType)
            parameter("sort", dishSortType.value)
            parameter("page", page)
            parameter("size", size)
        }

        return response.toResult()
    }

    suspend fun fetchMenuDishesForVisitor(
        page: Int,
        size: Int
    ): NetworkResult<PaginationResponseModel<DishResponseModel>> {
        val response = httpClient.get(ApiConstants.DISH_VISITOR) {
            parameter("page", page)
            parameter("size", size)
        }
        return response.toResult()
    }

    suspend fun fetchDishDetail(
        id: String
    ): NetworkResult<DishDetailsResponseModel> {
        val response = httpClient.get(ApiConstants.DISH_DETAIL.replace("{dishId}", id)) {
        }

        return response.toResult()
    }

    suspend fun preOrderDish(
        reservationId: String,
        dishId: String,
        quantity: Int
    ): ApiResponseWrapper<NetworkResult<Unit>> {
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

        return ApiResponseWrapper(response.status.value, response.toResult())
    }

}