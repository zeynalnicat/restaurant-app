package com.example.greentasty.feature.dashboard.shared.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.shared.domain.FeedbackRequestEntity
import com.example.greentasty.feature.dashboard.shared.domain.repository.FeedbackRepository
import org.koin.core.annotation.Factory

@Factory
class SubmitAnonymousFeedbackUseCase(
    private val repository: FeedbackRepository
) : BaseUseCase<SubmitAnonymousFeedbackUseCase.Params, Result<String?>>() {
    override suspend fun execute(params: Params): Result<String?> {
        return repository.submitAnonymousFeedback(
            reservationId = params.reservationId,
            token = params.token,
            feedbacks = params.feedbacks
        )
    }

    data class Params(
        val reservationId: String,
        val token: String,
        val feedbacks: FeedbackRequestEntity
    )
}
