package com.example.greentasty.feature.dashboard.cart.data.network

import com.example.greentasty.core.common.ApiResult
import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.feature.dashboard.cart.data.model.CartResponseModel
import com.example.greentasty.feature.dashboard.cart.data.model.OrderDishResponseModel
import com.example.greentasty.feature.dashboard.cart.data.model.OrdersResponseModel
import constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.bearerAuth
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

    suspend fun fetchCart(idToken: String): NetworkResponseModel<CartResponseModel> {
        return httpClient.get(ApiConstants.CART) {
            bearerAuth(idToken)
        }.body()
    }

    suspend fun modifyQuantity(
        idToken: String,
        reservationId: String,
        dishId: String,
        quantity: Int,
    ): ApiResult<NetworkResponseModel<OrderDishResponseModel>> {
        val httpResponse = httpClient.put(
            ApiConstants.CART_ITEM.replace("{reservationId}", reservationId)
                .replace("{itemId}", dishId)
        ) {
            setBody(mapOf("quantity" to quantity))
            bearerAuth(idToken)

        }
        return ApiResult(
            body = httpResponse.body(),
            statusCode = httpResponse.status.value,
        )

    }

    suspend fun deleteDish(
        idToken: String,
        reservationId: String,
        dishId: String,
    ): ApiResult<NetworkResponseModel<Unit>> {
        val httpResponse = httpClient.delete(
            ApiConstants.CART_ITEM.replace("{reservationId}", reservationId)
                .replace("{itemId}", dishId)
        ) {
            bearerAuth(idToken)
        }
        return ApiResult(
            body = httpResponse.body(),
            statusCode = httpResponse.status.value,
        )
    }

    suspend fun submitOrder(
        idToken: String,
        reservationId: String,
    ): NetworkResponseModel<OrdersResponseModel> {
        return httpClient.post(
            ApiConstants.SUBMIT_ORDER.replace(
                "{reservationId}",
                reservationId
            )
        ) {
            bearerAuth(idToken)
        }
            .body()
    }

    suspend fun cancelOrder(
        idToken: String,
        reservationId: String,
    ): ApiResult<NetworkResponseModel<Unit>> {
        val httpResponse = httpClient.delete(
            ApiConstants.CANCEL_ORDER.replace(
                "{reservationId}",
                reservationId
            )
        ) {
            bearerAuth(idToken)
        }
        return ApiResult(
            body = httpResponse.body(),
            statusCode = httpResponse.status.value,
        )

    }
}