package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory

@Factory
class SaveWaiterReservationsLocallyUseCase(
    private val repository: ReservationsRepository
): BaseUseCase<SaveWaiterReservationsLocallyUseCase.Params, Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {

        return repository.saveWaiterReservationsLocally(params.reservations)
    }


    data class Params(
        val reservations: List<WaiterReservationModel>
    )
}