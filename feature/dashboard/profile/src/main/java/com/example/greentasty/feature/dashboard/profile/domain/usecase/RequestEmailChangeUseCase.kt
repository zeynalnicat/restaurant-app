package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.profile.domain.model.RequestEmailChangeModel
import com.example.greentasty.feature.dashboard.profile.domain.repository.ProfileRepository
import org.koin.core.annotation.Factory


@Factory
class RequestEmailChangeUseCase(
    private val repository: ProfileRepository
) : BaseUseCase<RequestEmailChangeUseCase.Params, Result<RequestEmailChangeModel>>() {

    override suspend fun execute(params: Params): Result<RequestEmailChangeModel> {
        return repository.requestEmailChange(params.email)
    }


    data class Params(
        val email: String
    )
}