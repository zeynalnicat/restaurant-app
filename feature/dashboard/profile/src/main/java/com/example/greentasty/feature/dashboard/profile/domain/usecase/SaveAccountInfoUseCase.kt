package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.profile.domain.repository.ProfileRepository
import org.koin.core.annotation.Factory


@Factory
class SaveAccountInfoUseCase(private val profileRepository: ProfileRepository) :
    BaseUseCase<SaveAccountInfoUseCase.Params, Result<Unit>>() {
    override suspend fun execute(params: Params):Result<Unit> {
        return profileRepository.saveAccount(params.firstName,params.lastName,params.profileUri)
    }


    data class Params(
        val firstName: String,
        val lastName: String,
        val profileUri: String?
    )
}