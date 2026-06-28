package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.TimeSlotModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory

@Factory
class GetAvailableTimesUseCase(private val repository: ReservationsRepository) :
    BaseUseCase<Unit, Result<List<TimeSlotModel>>>() {
    override suspend fun execute(params: Unit): Result<List<TimeSlotModel>> {
        return repository.getAvailableTimes()
    }
}
