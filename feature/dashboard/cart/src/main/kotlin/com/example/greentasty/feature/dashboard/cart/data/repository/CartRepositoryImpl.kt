package com.example.greentasty.feature.dashboard.cart.data.repository

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.database.TokenStorage
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.cart.data.mapper.toModel
import com.example.greentasty.feature.dashboard.cart.data.network.CartApi
import com.example.greentasty.feature.dashboard.cart.domain.model.CartDishModel
import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel
import com.example.greentasty.feature.dashboard.cart.domain.model.OrderModel
import com.example.greentasty.feature.dashboard.cart.domain.repository.CartRepository
import org.koin.core.annotation.Single

@Single
class CartRepositoryImpl(
    private val cartApi: CartApi,
    private val tokenStorage: TokenStorage
) : BaseRepository(), CartRepository {

    override suspend fun fetchOrders(): Result<CartModel> {
        return safeResult {
            val idToken = tokenStorage.getIdToken() ?: ""
            val response = cartApi.fetchCart(idToken)

            val data = response.data ?: throw AppException.HttpException(
                code = 500, errorBody =
                    response.message ?: AppErrors.UNKNOWN_ERROR
            )

            data.toModel()
        }
    }

    override suspend fun modifyQuantity(
        reservationId: String,
        itemId: String,
        quantity: Int
    ): Result<CartDishModel> {
        return safeResult {
            val idToken = tokenStorage.getIdToken() ?: ""
            val response = cartApi.modifyQuantity(idToken, reservationId, itemId, quantity)


            val data = response.body.data ?: throw AppException.HttpException(
                code = response.statusCode)

            data.toModel()
        }

    }

    override suspend fun deleteDish(
        reservationId: String,
        itemId: String
    ): Result<Unit> {
        return safeResult {
            val idToken = tokenStorage.getIdToken() ?: ""
            val response = cartApi.deleteDish(idToken, reservationId, itemId)
            if (response.statusCode != 200) {
                throw AppException.HttpException(
                    code = response.statusCode
                )
            }

        }
    }

    override suspend fun submitOrder(reservationId: String): Result<OrderModel> {
         return safeResult {
             val idToken = tokenStorage.getIdToken() ?: ""
             val response = cartApi.submitOrder(idToken, reservationId)
             val data = response.data ?: throw AppException.HttpException(
                 code = 500, errorBody =
                 response.message ?: AppErrors.UNKNOWN_ERROR
             )

             data.toModel()

         }
    }

    override suspend fun cancelOrder(reservationId: String): Result<Unit> {
         return safeResult {
             val idToken = tokenStorage.getIdToken() ?: ""
             val response = cartApi.cancelOrder(idToken, reservationId)
             if (response.statusCode != 200) {
                 throw AppException.HttpException(
                     code = response.statusCode
                 )
             }
         }
    }


}
