package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.profile.domain.repository.ProfileRepository
import org.koin.core.annotation.Factory


@Factory
class VerifyEmailChangeUseCase(
    private val repository: ProfileRepository
) : BaseUseCase<VerifyEmailChangeUseCase.Params, Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {
        return repository.verifyEmailChange(params.email, params.code)
    }

    data class Params(
        val email: String,
        val code: String
    )
}