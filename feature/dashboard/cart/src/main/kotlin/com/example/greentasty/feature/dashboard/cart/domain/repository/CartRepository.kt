package com.example.greentasty.feature.dashboard.cart.domain.repository

import com.example.greentasty.feature.dashboard.cart.domain.model.CartDishModel
import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel
import com.example.greentasty.feature.dashboard.cart.domain.model.Order
import com.example.greentasty.feature.dashboard.cart.domain.model.OrderModel

interface CartRepository {

    suspend fun fetchOrders(): Result<CartModel>

    suspend fun modifyQuantity(reservationId: String, itemId: String, quantity: Int): Result<CartDishModel>

    suspend fun deleteDish(reservationId: String, itemId: String): Result<Unit>

    suspend fun submitOrder(reservationId: String): Result<OrderModel>

    suspend fun cancelOrder(reservationId: String): Result<Unit>

    suspend fun editSubmittedOrder(reservationId: String, orderRequestModel: Order): Result<OrderModel>
}

