package com.example.greentasty.feature.dashboard.cart.domain.repository

import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel

interface CartRepository {

    suspend fun fetchNotSubmittedOrders(): Result<List<CartModel>>

    suspend fun fetchSubmittedOrders(): Result<List<CartModel>>
}