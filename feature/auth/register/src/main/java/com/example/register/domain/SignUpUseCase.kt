package com.example.register.domain

import com.example.greentasty.core.common.BaseUseCase
import org.koin.core.annotation.Factory

@Factory
class SignUpUseCase(private val repository: RegistrationRepository) :
    BaseUseCase<SignUpUseCase.Params, Result<Unit>>() {

    override suspend fun execute(params: Params): Result<Unit> {
        return repository.signUp(
            firstName = params.firstName,
            lastName = params.lastName,
            email = params.email,
            password = params.password
        )
    }

    data class Params(
        val firstName: String,
        val lastName: String,
        val email: String,
        val password: String
    )
}