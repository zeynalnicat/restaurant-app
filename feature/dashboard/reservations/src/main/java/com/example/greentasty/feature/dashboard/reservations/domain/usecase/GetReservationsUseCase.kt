package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationsModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory

@Factory
class GetReservationsUseCase(private val repository: ReservationsRepository) :
    BaseUseCase<Unit, Result<List<UserReservationsModel>>>() {
    override suspend fun execute(params: Unit): Result<List<UserReservationsModel>> {
        return repository.getReservations()
    }


}