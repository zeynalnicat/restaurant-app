package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.domain.repository.ProfileRepository
import org.koin.core.annotation.Factory


@Factory
class UpdateProfileLocallyUseCase(
    private val repository: ProfileRepository,
): BaseUseCase<UpdateProfileLocallyUseCase.Params, Result<Unit>>(){

    override suspend fun execute(params: Params): Result<Unit> {
        return repository.updateProfileLocally(params.profile)
    }


    data class Params(
        val profile: ProfileModel
    )
}