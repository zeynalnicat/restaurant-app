package com.example.greentasty.feature.dashboard.cart.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.cart.domain.model.OrderModel
import com.example.greentasty.feature.dashboard.cart.domain.repository.CartRepository
import org.koin.core.annotation.Factory


@Factory
class SubmitOrderUseCase(
    private val repository: CartRepository
) : BaseUseCase<SubmitOrderUseCase.Params, Result<OrderModel>>() {
    override suspend fun execute(params: Params): Result<OrderModel> {
        return repository.submitOrder(params.reservationId)
    }

    data class Params(
        val reservationId: String,
    )
}