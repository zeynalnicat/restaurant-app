package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory


@Factory
class CancelReservationUseCase(
    private val repository: ReservationsRepository
) : BaseUseCase<CancelReservationUseCase.Params, Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {
        return repository.cancelReservation(params.reservationId)
    }

    data class Params(
        val reservationId: String,
    )
}