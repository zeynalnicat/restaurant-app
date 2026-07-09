package com.example.greentasty.feature.dashboard.shared.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.shared.domain.WaiterDetailsModel
import com.example.greentasty.feature.dashboard.shared.domain.repository.FeedbackRepository
import org.koin.core.annotation.Factory

@Factory
class GetReservationWaiterDetailsUseCase(
    private val repository: FeedbackRepository
) : BaseUseCase<GetReservationWaiterDetailsUseCase.Params, Result<WaiterDetailsModel>>() {
    override suspend fun execute(params: Params): Result<WaiterDetailsModel> {
        return repository.getFeedbackDetails(params.reservationId)
    }

    data class Params(
        val reservationId: String,
    )
}
