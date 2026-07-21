package com.example.greentasty.feature.auth.reset_password.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.auth.reset_password.domain.model.RequestResetResponseModel
import com.example.greentasty.feature.auth.reset_password.domain.repository.ResetPasswordRepository
import org.koin.core.annotation.Factory


@Factory
class RequestResetUseCase(
    private val repository: ResetPasswordRepository
) : BaseUseCase<RequestResetUseCase.Params, Result<RequestResetResponseModel>>() {
    override suspend fun execute(params: Params): Result<RequestResetResponseModel> {
        return repository.requestPasswordReset(params.email)
    }


    data class Params(
        val email: String
    )
}