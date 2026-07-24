package com.example.register.domain

import com.example.greentasty.core.common.BaseUseCase
import org.koin.core.annotation.Factory

@Factory
class ConfirmSignUpUseCase(private val repository: RegistrationRepository) :
    BaseUseCase<ConfirmSignUpUseCase.Params, Result<Unit>>() {

    override suspend fun execute(params: Params): Result<Unit> {
        return repository.confirmSignUp(
            email = params.email,
            confirmationCode = params.confirmationCode
        )
    }

    data class Params(
        val email: String,
        val confirmationCode: String
    )
}
