package com.example.greentasty.feature.auth.reset_password.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.auth.reset_password.domain.repository.ResetPasswordRepository
import org.koin.core.annotation.Factory


@Factory
class ConfirmResetPasswordUseCase(
    private val repository: ResetPasswordRepository
): BaseUseCase<ConfirmResetPasswordUseCase.Params,Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {
        return repository.resetPassword(params.resetToken, params.newPassword)
    }


    data class Params(
        val resetToken: String,
        val newPassword: String
    )
}