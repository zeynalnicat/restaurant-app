package com.example.greentasty.feature.dashboard.cart.data.network

import com.example.greentasty.core.common.ApiResult
import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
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

    suspend fun fetchCart(): NetworkResponseModel<CartResponseModel> {
        return httpClient.get(ApiConstants.CART).body()
    }

    suspend fun modifyQuantity(
        reservationId: String,
        dishId: String,
        quantity: Int,
    ): ApiResult<NetworkResponseModel<OrderDishResponseModel>> {
        val httpResponse = httpClient.put(
            ApiConstants.CART_ITEM.replace("{reservationId}", reservationId)
                .replace("{itemId}", dishId)
        ) {
            setBody(mapOf("quantity" to quantity))

        }
        return ApiResult(
            body = httpResponse.body(),
            statusCode = httpResponse.status.value,
        )

    }

    suspend fun deleteDish(
        reservationId: String,
        dishId: String,
    ): ApiResult<NetworkResponseModel<Unit>> {
        val httpResponse = httpClient.delete(
            ApiConstants.CART_ITEM.replace("{reservationId}", reservationId)
                .replace("{itemId}", dishId)
        )

        return ApiResult(
            body = httpResponse.body(),
            statusCode = httpResponse.status.value,
        )
    }

    suspend fun submitOrder(
        reservationId: String,
    ): NetworkResponseModel<OrdersResponseModel> {
        return httpClient.post(
            ApiConstants.SUBMIT_ORDER.replace(
                "{reservationId}",
                reservationId
            )
        )
            .body()
    }

    suspend fun cancelOrder(
        reservationId: String,
    ): ApiResult<NetworkResponseModel<Unit>> {
        val httpResponse = httpClient.delete(
            ApiConstants.CANCEL_ORDER.replace(
                "{reservationId}",
                reservationId
            )
        )
        return ApiResult(
            body = httpResponse.body(),
            statusCode = httpResponse.status.value,
        )

    }

    suspend fun modifySubmittedOrder(
        reservationId: String,
        orderRequestDto: OrderRequestDto,
    ): ApiResult<NetworkResponseModel<OrdersResponseModel>> {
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
        return ApiResult(
            body = httpResponse.body(),
            statusCode = httpResponse.status.value,
        )

    }
}