package com.example.register.domain

import com.example.greentasty.core.common.BaseUseCase
import org.koin.core.annotation.Factory

@Factory
class ResendVerificationCodeUseCase(private val repository: RegistrationRepository) :
    BaseUseCase<ResendVerificationCodeUseCase.Params, Result<ResendVerificationCodeResult>>() {

    override suspend fun execute(params: Params): Result<ResendVerificationCodeResult> {
        return repository.resendVerificationCode(email = params.email)
    }

    data class Params(val email: String)
}
