package com.example.greentasty.feature.dashboard.book_table.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.BookTableRepository
import com.example.greentasty.feature.dashboard.book_table.domain.model.ConfirmedReservationModel
import org.koin.core.annotation.Factory


@Factory
class EditReservationUseCase(
    private val repository: BookTableRepository
): BaseUseCase<EditReservationUseCase.Params,Result<ConfirmedReservationModel>>() {
    override suspend fun execute(params: Params): Result<ConfirmedReservationModel> {
        return repository.editReservation(
            reservationId = params.reservationId,
            timeSlotId = params.timeSlotId,
            date = params.date,
            guests = params.guests
        )
    }


    data class Params(
        val reservationId:String,
        val timeSlotId:String,
        val date: String,
        val guests: Int
    )
}