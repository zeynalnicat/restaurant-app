package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.feature.dashboard.profile.domain.repository.ProfileRepository
import org.koin.core.annotation.Factory

@Factory
class SignOutUseCase(
    private val repository: ProfileRepository
): BaseUseCase<Unit,Result<Unit>>() {
    override suspend fun execute(params: Unit): Result<Unit> {
        return repository.signOut()
    }

}