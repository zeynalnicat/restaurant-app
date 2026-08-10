package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory

@Factory
class SaveUserReservationsLocallyUseCase(
    private val reservationsRepository: ReservationsRepository
): BaseUseCase<SaveUserReservationsLocallyUseCase.Params, Result<Unit>>(){

    override suspend fun execute(params: Params):Result<Unit> {
        return reservationsRepository.saveReservationsLocally(params.reservations)
    }

    data class Params(
        val reservations: List<UserReservationModel>
    )
}