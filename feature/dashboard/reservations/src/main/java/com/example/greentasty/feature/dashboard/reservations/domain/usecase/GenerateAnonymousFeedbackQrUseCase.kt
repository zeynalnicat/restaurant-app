package com.example.greentasty.feature.dashboard.reservations.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.reservations.domain.model.AnonymousFeedbackQrModel
import com.example.greentasty.feature.dashboard.reservations.domain.repository.ReservationsRepository
import org.koin.core.annotation.Factory

@Factory
class GenerateAnonymousFeedbackQrUseCase(
    private val repository: ReservationsRepository,
) : BaseUseCase<String, Result<AnonymousFeedbackQrModel>>() {

    override suspend fun execute(params: String): Result<AnonymousFeedbackQrModel> {
        return repository.generateAnonymousFeedbackQr(params)
    }
}
