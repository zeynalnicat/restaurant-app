package com.example.greentasty.feature.dashboard.book_table.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.book_table.domain.BookTableRepository
import org.koin.core.annotation.Factory

@Factory
class CancelReservationUseCase(private val repository: BookTableRepository): BaseUseCase<CancelReservationUseCase.Params,Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {
        return repository.cancelReservation(params.reservationId)

    }


    data class Params(
        val reservationId: String,
    )
}