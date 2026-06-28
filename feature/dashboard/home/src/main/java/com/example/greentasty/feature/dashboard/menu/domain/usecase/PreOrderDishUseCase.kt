package com.example.greentasty.feature.dashboard.menu.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.menu.domain.repository.MenuRepository
import org.koin.core.annotation.Factory


@Factory
class PreOrderDishUseCase(
    private val repository: MenuRepository
) : BaseUseCase<PreOrderDishUseCase.Params, Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {
        return repository.preOrderDish(params.reservationId, params.dishId, params.quantity)
    }


    data class Params(
        val reservationId: String,
        val dishId: String,
        val quantity: Int
    )


}