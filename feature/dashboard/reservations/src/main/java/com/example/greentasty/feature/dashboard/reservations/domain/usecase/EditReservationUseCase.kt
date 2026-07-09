package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.UserReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory


@Factory
class EditReservationUseCase(
    private val repository: ReservationsRepository
): BaseUseCase<EditReservationUseCase.Params,Result<UserReservationModel>>() {
    override suspend fun execute(params: Params): Result<UserReservationModel> {
        return repository.editReservation(
            reservationId = params.reservationId,
            date = params.date,
            timeSlotId = params.timeSlotId,
            guestCount = params.guestCount
        )
    }


    data class Params(
        val reservationId:String,
        val date:String,
        val timeSlotId:String,
        val guestCount: Int,
    )
}