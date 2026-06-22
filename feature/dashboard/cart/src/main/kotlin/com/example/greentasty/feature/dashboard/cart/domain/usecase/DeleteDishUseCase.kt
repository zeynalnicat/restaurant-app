package com.example.greentasty.feature.dashboard.cart.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.cart.domain.repository.CartRepository
import org.koin.core.annotation.Factory


@Factory
class DeleteDishUseCase(
    private val repository: CartRepository
) : BaseUseCase<DeleteDishUseCase.Params, Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {
        return repository.deleteDish(params.reservationId, params.itemId)
    }


    data class Params(
        val reservationId: String,
        val itemId: String,
    )
}