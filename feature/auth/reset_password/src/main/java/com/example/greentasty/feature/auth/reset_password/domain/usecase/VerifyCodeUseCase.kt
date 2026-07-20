package com.example.greentasty.feature.auth.reset_password.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.auth.reset_password.domain.model.VerifyPasswordResponseModel
import com.example.greentasty.feature.auth.reset_password.domain.repository.ResetPasswordRepository
import org.koin.core.annotation.Factory


@Factory
class VerifyCodeUseCase(
    private val repository: ResetPasswordRepository
) : BaseUseCase<VerifyCodeUseCase.Params, Result<VerifyPasswordResponseModel>>() {
    override suspend fun execute(params: Params): Result<VerifyPasswordResponseModel> {
        return repository.verifyCode(params.email, params.code)

    }


    data class Params(
        val email: String,
        val code: String
    )
}