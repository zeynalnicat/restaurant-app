package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.profile.domain.repository.ProfileRepository
import org.koin.core.annotation.Factory


@Factory
class ChangePasswordUseCase(private val profileRepository: ProfileRepository) :
    BaseUseCase<ChangePasswordUseCase.Params, Result<Unit>>() {


    override suspend fun execute(params: Params): Result<Unit> {
        return profileRepository.changePassword(
            params.oldPassword,
            params.newPassword,
            params.confirmPassword
        )
    }


    data class Params(
        val oldPassword: String,
        val newPassword: String,
        val confirmPassword: String
    )


}