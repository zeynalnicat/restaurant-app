package com.example.greentasty.feature.auth.login.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.auth.login.domain.LoginRepository
import org.koin.core.annotation.Factory


@Factory
class LoginAsGuestUseCase(
    private val loginRepository: LoginRepository
): BaseUseCase<Unit, Result<Unit>>()  {


    override suspend fun execute(params: Unit): Result<Unit> {
        return loginRepository.loginAsGuest()
    }

}