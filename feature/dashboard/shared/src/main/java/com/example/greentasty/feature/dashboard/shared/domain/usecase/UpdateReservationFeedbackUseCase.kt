package com.example.greentasty.feature.dashboard.shared.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestEntity
import com.example.greentasty.feature.dashboard.shared.domain.repository.FeedbackRepository
import org.koin.core.annotation.Factory

@Factory
class UpdateReservationFeedbackUseCase(
    private val repository: FeedbackRepository
) : BaseUseCase<UpdateReservationFeedbackUseCase.Params, Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {
        return repository.updateFeedback(
            reservationId = params.reservationId,
            feedbacks = params.feedbacks
        )
    }

    data class Params(
        val reservationId: String,
        val feedbacks: FeedbackRequestEntity
    )
}
