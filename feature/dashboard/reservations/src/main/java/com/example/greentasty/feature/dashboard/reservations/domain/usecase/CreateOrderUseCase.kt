package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.OrderDishModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory


@Factory
class CreateOrderUseCase(
    private val repository: ReservationsRepository
) : BaseUseCase<CreateOrderUseCase.Params, Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {
        return repository.createOrder(
            params.reservationId,
            params.items
        )
    }


    data class Params(
        val reservationId: String,
        val items: List<OrderDishModel>,
    )
}