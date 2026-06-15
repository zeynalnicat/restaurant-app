package com.example.greentasty.feature.dashboard.book_table.domain

import com.example.greentasty.core.common.BaseUseCase
import org.koin.core.annotation.Factory

@Factory
class MakeReservationUseCase(
    private val repository: BookTableRepository
) : BaseUseCase<MakeReservationUseCase.Params, Result<ConfirmedReservationModel>>() {

    override suspend fun execute(params: Params): Result<ConfirmedReservationModel> {
        return repository.makeReservation(
            tableId = params.tableId,
            timeSlotId = params.timeSlotId,
            locationId = params.locationId,
            date = params.date,
            guests = params.guests
        )
    }

    data class Params(
        val tableId: String,
        val timeSlotId: String,
        val locationId: String,
        val date: String,
        val guests: Int
    )
}
