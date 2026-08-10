package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.WaiterReservationModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory

@Factory
class GetWaiterReservationsUseCase(
    private val repository: ReservationsRepository
) : BaseUseCase<GetWaiterReservationsUseCase.Params, Result<List<WaiterReservationModel>>>() {
    override suspend fun execute(params: Params): Result<List<WaiterReservationModel>> {
        return repository.getWaiterReservations(
            date = params.date,
            timeSlotId = params.timeSlotId,
            tableId = params.tableId
        ).fold(
            onSuccess = { Result.success(it) },
            onFailure = { repository.getWaiterReservationsFromLocal() }
        )
    }


    data class Params(
        val date: String,
        val timeSlotId: String?,
        val tableId: String?,
    )
}