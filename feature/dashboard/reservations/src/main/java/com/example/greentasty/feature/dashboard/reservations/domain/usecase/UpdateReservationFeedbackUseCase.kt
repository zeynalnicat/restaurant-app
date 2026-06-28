package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackType
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory


@Factory
class UpdateReservationFeedbackUseCase(
    private val repository: ReservationsRepository
) : BaseUseCase<UpdateReservationFeedbackUseCase.Params, Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {
        return repository.updateFeedback(
            reservationId = params.reservationId,
            type = params.type,
            description = params.description,
            rating = params.rating
        )

    }

    data class Params(
        val reservationId: String,
        val type: FeedbackType,
        val description: String,
        val rating: Double
    )
}