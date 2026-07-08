package com.example.greentasty.feature.dashboard.shared.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackDetailModel
import com.example.greentasty.feature.dashboard.shared.domain.repository.FeedbackRepository
import org.koin.core.annotation.Factory

@Factory
class GetReservationFeedbackUseCase(
    private val repository: FeedbackRepository,
): BaseUseCase<GetReservationFeedbackUseCase.Params, Result<List<FeedbackDetailModel>>>() {
    override suspend fun execute(params: Params): Result<List<FeedbackDetailModel>> {
        return repository.getFeedback(params.reservationId)
    }

    data class Params(
        val reservationId: String,
    )
}
