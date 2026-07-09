package com.example.greentasty.feature.dashboard.cart.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.cart.data.mapper.toDto
import com.example.greentasty.feature.dashboard.cart.data.mapper.toModel
import com.example.greentasty.feature.dashboard.cart.data.model.CartResponseModel
import com.example.greentasty.feature.dashboard.cart.data.network.CartApi
import com.example.greentasty.feature.dashboard.cart.domain.model.CartDishModel
import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel
import com.example.greentasty.feature.dashboard.cart.domain.model.Order
import com.example.greentasty.feature.dashboard.cart.domain.model.OrderModel
import com.example.greentasty.feature.dashboard.cart.domain.repository.CartRepository
import org.koin.core.annotation.Single

@Single
class CartRepositoryImpl(
    private val cartApi: CartApi,
) : BaseRepository(), CartRepository {

    override suspend fun fetchOrders(): Result<CartModel> {
        return safeResult {

            when (val response = cartApi.fetchCart()) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(code = 500, errorBody = response.message)
                }

                is NetworkResult.Success<CartResponseModel> -> {
                    response.data.toModel()
                }
            }

        }
    }

    override suspend fun modifyQuantity(
        reservationId: String,
        itemId: String,
        quantity: Int
    ): Result<CartDishModel> {
        return safeResult {
            val response = cartApi.modifyQuantity(reservationId, itemId, quantity)


            val data = response.body ?: throw AppException.HttpException(
                code = response.statusCode
            )

            data.toModel()
        }

    }

    override suspend fun deleteDish(
        reservationId: String,
        itemId: String
    ): Result<Unit> {
        return safeResult {

            val response = cartApi.deleteDish(reservationId, itemId)
            if (response.statusCode != 200) {
                throw AppException.HttpException(
                    code = response.statusCode
                )
            }

        }
    }

    override suspend fun submitOrder(reservationId: String): Result<OrderModel> {
        return safeResult {

            when(val response = cartApi.submitOrder(reservationId)){
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(code = 500, errorBody = response.message)
                }
                is NetworkResult.Success -> {
                    response.data.toModel()
                }
            }


        }
    }

    override suspend fun cancelOrder(reservationId: String): Result<Unit> {
        return safeResult {
            val response = cartApi.cancelOrder(reservationId)
            if (response.statusCode != 200) {
                throw AppException.HttpException(
                    code = response.statusCode
                )
            }
        }
    }


    override suspend fun editSubmittedOrder(
        reservationId: String,
        orderRequestModel: Order
    ): Result<OrderModel> {
        return safeResult {
            val response = cartApi.modifySubmittedOrder(reservationId, orderRequestModel.toDto())
            val data = response.body ?: throw AppException.HttpException(
                code = response.statusCode
            )
            data.toModel()
        }
    }


}
