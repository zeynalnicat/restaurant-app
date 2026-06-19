package com.example.greentasty.feature.dashboard.cart.data.repository

import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel
import com.example.greentasty.feature.dashboard.cart.domain.repository.CartRepository
import org.koin.core.annotation.Single

@Single
class CartRepositoryImpl: BaseRepository(), CartRepository {
    override suspend fun fetchNotSubmittedOrders(): Result<List<CartModel>> {
        return safeResult {
            listOf( CartModel.mock,)

        }
    }

    override suspend fun fetchSubmittedOrders(): Result<List<CartModel>> {
        return safeResult {
            listOf( CartModel.mock,)

        }
    }
}