package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory

@Factory
class RemoveReservationFromLocalUseCase(
    private val repository: ReservationsRepository
) : BaseUseCase<Unit, Result<Unit>>() {
    override suspend fun execute(params: Unit): Result<Unit> {
        return repository.removeReservationsFromLocal()
    }

}
