package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.FeedbackModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory

@Factory
class GetFeedbackDetailsUseCase(
    private val repository: ReservationsRepository
) :
    BaseUseCase<GetFeedbackDetailsUseCase.Params, Result<FeedbackModel>>() {
    override suspend fun execute(params: Params): Result<FeedbackModel> {
        return repository.getFeedbackDetails(params.reservationId)
    }


    data class Params(
        val reservationId: String,
    )
}