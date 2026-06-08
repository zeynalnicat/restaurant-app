package com.example.greentasty.feature.dashboard.profile.domain.usecase


import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.domain.repository.ProfileRepository
import org.koin.core.annotation.Factory

@Factory
class GetProfileUseCase(
    private val profileRepository: ProfileRepository
) : BaseUseCase<Unit, Result<ProfileModel>>() {

    override suspend fun execute(params: Unit): Result<ProfileModel> {
        return profileRepository.getProfile()
    }
}
