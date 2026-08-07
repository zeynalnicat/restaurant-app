package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.domain.repository.ProfileRepository
import org.koin.core.annotation.Factory

@Factory
class RemoveProfileFromLocalUseCase(
    private val repository: ProfileRepository,
): BaseUseCase<RemoveProfileFromLocalUseCase.Params, Result<Unit>>() {
    override suspend fun execute(params: Params): Result<Unit> {
        return repository.removeProfileFromLocal()
    }


    data class Params(
        val profile: ProfileModel
    )
}