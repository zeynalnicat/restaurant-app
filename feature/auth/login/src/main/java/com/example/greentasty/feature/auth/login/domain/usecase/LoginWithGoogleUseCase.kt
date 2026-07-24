package com.example.greentasty.feature.auth.login.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.auth.login.domain.LoginRepository
import org.koin.core.annotation.Factory


@Factory
class LoginWithGoogleUseCase(
    private val repository: LoginRepository
) : BaseUseCase<LoginWithGoogleUseCase.Params, Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {
        return repository.loginWithGoogle(params.token)
    }


    data class Params(
        val token: String
    )
}