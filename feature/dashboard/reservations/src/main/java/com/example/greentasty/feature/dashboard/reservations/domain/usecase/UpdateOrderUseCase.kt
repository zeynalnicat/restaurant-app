package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.OrderDishModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory

@Factory
class UpdateOrderUseCase(
    private val repository: ReservationsRepository
) : BaseUseCase<UpdateOrderUseCase.Params, Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {
        return repository.updateOrder(params.reservationId, params.items)
    }


    data class Params(
        val reservationId: String,
        val items: List<OrderDishModel>
    )
}