package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import com.example.greentasty.feature.dashboard.reservations.presentation.model.CustomerType
import org.koin.core.annotation.Factory

@Factory
class CreateReservationUseCase(
    private val repository: ReservationsRepository,
) : BaseUseCase<CreateReservationUseCase.Params, Result<WaiterReservationModel>>() {

    override suspend fun execute(params: Params): Result<WaiterReservationModel> {
        return repository.createReservation(
            guestType = params.guestType,
            customerId = params.customerId,
            tableId = params.tableId,
            timeSlotId = params.timeSlotId,
            date = params.date,
            guests = params.guests,
        )
    }

    data class Params(
        val guestType: CustomerType,
        val customerId: String? = null,
        val tableId: String,
        val timeSlotId: String,
        val date: String,
        val guests: Int,
    )
}
