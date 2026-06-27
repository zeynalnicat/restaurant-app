package com.example.greentasty.feature.dashboard.cart.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.cart.domain.model.CartModel
import com.example.greentasty.feature.dashboard.cart.domain.repository.CartRepository
import org.koin.core.annotation.Factory


@Factory
class GetOrdersUseCase(
    private val cartRepository: CartRepository
) : BaseUseCase<Unit, Result<CartModel>>() {
    override suspend fun execute(params: Unit): Result<CartModel> {
        return cartRepository.fetchOrders()
    }


}