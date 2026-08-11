package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.core.database.UserPreferencesDataSource
import org.koin.core.annotation.Factory

@Factory
class UpdateWaiterUsernameUseCase(
    private val userPreferencesDataSource: UserPreferencesDataSource,
) : BaseUseCase<UpdateWaiterUsernameUseCase.Params, Unit>() {

    data class Params(val username: String)

    override suspend fun execute(params: Params) {
        userPreferencesDataSource.setWaiterUsername(params.username)
    }
}