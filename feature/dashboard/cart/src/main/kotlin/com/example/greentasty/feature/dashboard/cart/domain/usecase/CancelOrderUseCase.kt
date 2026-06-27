package com.example.greentasty.feature.dashboard.cart.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.cart.domain.repository.CartRepository
import org.koin.core.annotation.Factory


@Factory
class CancelOrderUseCase(
    private val repository: CartRepository
) : BaseUseCase<CancelOrderUseCase.Params, Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {
        return repository.cancelOrder(params.reservationId)
    }


    data class Params(
        val reservationId: String
    )
}