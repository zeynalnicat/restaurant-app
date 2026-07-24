package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.ReservationOrderModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory


@Factory
class GetOrderDetailUseCase(
    private val repository: ReservationsRepository
) : BaseUseCase<GetOrderDetailUseCase.Params, Result<ReservationOrderModel>>() {
    override suspend fun execute(params: Params): Result<ReservationOrderModel> {
        return repository.getReservationOrder(params.reservationId)
    }


    data class Params(
        val reservationId: String,
    )
}