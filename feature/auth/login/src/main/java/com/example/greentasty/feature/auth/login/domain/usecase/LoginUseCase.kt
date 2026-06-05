package com.example.greentasty.feature.auth.login.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.auth.login.domain.LoginRepository
import org.koin.core.annotation.Factory


@Factory
class LoginUseCase(
    private val loginRepository: LoginRepository
) : BaseUseCase<LoginUseCase.Params, Result<Unit>>() {


    override suspend fun execute(params: Params): Result<Unit> {
        return loginRepository.login(params.email, params.password)
    }

    data class Params(
        val email: String,
        val password: String
    )
}