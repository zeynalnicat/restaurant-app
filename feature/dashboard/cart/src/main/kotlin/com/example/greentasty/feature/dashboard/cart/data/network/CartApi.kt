package com.example.greentasty.feature.dashboard.cart.data.network

import com.example.greentasty.core.common.ApiResponseWrapper
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.core.network.toResult
import com.example.greentasty.feature.dashboard.cart.data.model.CartResponseModel
import com.example.greentasty.feature.dashboard.cart.data.model.OrderDishResponseModel
import com.example.greentasty.feature.dashboard.cart.data.model.OrderRequestDto
import com.example.greentasty.feature.dashboard.cart.data.model.OrdersResponseModel
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import org.koin.core.annotation.Single


@Single
class CartApi(
    private val httpClient: HttpClient
) {

    suspend fun fetchCart(): NetworkResult<CartResponseModel> {
        return httpClient.get(ApiConstants.CART).toResult()
    }

    suspend fun modifyQuantity(
        reservationId: String,
        dishId: String,
        quantity: Int,
    ): ApiResponseWrapper<OrderDishResponseModel> {
        val httpResponse = httpClient.put(
            ApiConstants.CART_ITEM.replace("{reservationId}", reservationId)
                .replace("{itemId}", dishId)
        ) {
            setBody(mapOf("quantity" to quantity))

        }
        return ApiResponseWrapper(
            body = httpResponse.body(),
            statusCode = httpResponse.status.value,
        )

    }

    suspend fun deleteDish(
        reservationId: String,
        dishId: String,
    ): ApiResponseWrapper<Unit> {
        val httpResponse = httpClient.delete(
            ApiConstants.CART_ITEM.replace("{reservationId}", reservationId)
                .replace("{itemId}", dishId)
        )

        return ApiResponseWrapper(
            body = httpResponse.body(),
            statusCode = httpResponse.status.value,
        )
    }

    suspend fun submitOrder(
        reservationId: String,
    ): NetworkResult<OrdersResponseModel> {
        return httpClient.post(
            ApiConstants.SUBMIT_ORDER.replace(
                "{reservationId}",
                reservationId
            )
        )
            .toResult()
    }

    suspend fun cancelOrder(
        reservationId: String,
    ): ApiResponseWrapper<Unit> {
        val httpResponse = httpClient.delete(
            ApiConstants.CANCEL_ORDER.replace(
                "{reservationId}",
                reservationId
            )
        )
        return ApiResponseWrapper(
            body = httpResponse.body(),
            statusCode = httpResponse.status.value,
        )

    }

    suspend fun modifySubmittedOrder(
        reservationId: String,
        orderRequestDto: OrderRequestDto,
    ): ApiResponseWrapper<OrdersResponseModel> {
        val httpResponse = httpClient.put(
            ApiConstants.CART_EDIT_SUBMITTED_ORDER.replace(
                "{reservationId}",
                reservationId
            )
        ) {
            setBody(
                orderRequestDto
            )
        }
        return ApiResponseWrapper(
            body = httpResponse.body(),
            statusCode = httpResponse.status.value,
        )

    }
}