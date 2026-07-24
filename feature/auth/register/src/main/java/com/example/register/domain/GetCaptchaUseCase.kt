package com.example.register.domain

import com.example.greentasty.core.common.BaseUseCase
import org.koin.core.annotation.Factory

@Factory
class GetCaptchaUseCase(private val repository: RegistrationRepository) :
    BaseUseCase<Unit, Result<CaptchaModel>>() {

    override suspend fun execute(params: Unit): Result<CaptchaModel> {
        return repository.getCaptcha()
    }
}
