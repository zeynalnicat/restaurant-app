package com.example.greentasty.feature.dashboard.profile.domain.usecase

import BaseUseCase
import com.example.greentasty.feature.dashboard.profile.domain.repository.ProfileRepository
import org.koin.core.annotation.Factory


@Factory
class ChangePasswordUseCase(private val profileRepository: ProfileRepository) :
    BaseUseCase<ChangePasswordUseCase.Params, Unit>() {


    override suspend fun execute(params: Params) {
        profileRepository.changePassword(params.password)
    }


    data class Params(
        val password: String,
    )


}