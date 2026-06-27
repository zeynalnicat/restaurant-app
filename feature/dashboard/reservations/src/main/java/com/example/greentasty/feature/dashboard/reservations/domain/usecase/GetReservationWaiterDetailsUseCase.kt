package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterDetailsModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory

@Factory
class GetReservationWaiterDetailsUseCase(
    private val repository: ReservationsRepository
) :
    BaseUseCase<GetReservationWaiterDetailsUseCase.Params, Result<WaiterDetailsModel>>() {
    override suspend fun execute(params: Params): Result<WaiterDetailsModel> {
        return repository.getFeedbackDetails(params.reservationId)
    }


    data class Params(
        val reservationId: String,
    )
}