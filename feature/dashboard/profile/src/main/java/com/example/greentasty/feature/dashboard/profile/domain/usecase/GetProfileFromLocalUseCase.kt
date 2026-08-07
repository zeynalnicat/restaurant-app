package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory


@Factory
class GetProfileFromLocalUseCase(
    private val repository: ProfileRepository,
) : BaseUseCase<Unit, Result<Flow<ProfileModel?>>>() {

    override suspend fun execute(params: Unit): Result<Flow<ProfileModel?>> {
        return repository.getProfileFromLocal()
    }


}