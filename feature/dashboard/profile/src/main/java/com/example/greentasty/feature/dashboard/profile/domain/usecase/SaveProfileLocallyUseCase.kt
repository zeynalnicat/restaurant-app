package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.domain.repository.ProfileRepository
import org.koin.core.annotation.Factory


@Factory
class SaveProfileLocallyUseCase(
    private val repository: ProfileRepository,
): BaseUseCase<SaveProfileLocallyUseCase.Params, Result<Unit>>() {

    override suspend fun execute(params: Params): Result<Unit> {
        return repository.saveProfileLocally(params.profile)
    }


    data class Params(
        val profile: ProfileModel
    )
}