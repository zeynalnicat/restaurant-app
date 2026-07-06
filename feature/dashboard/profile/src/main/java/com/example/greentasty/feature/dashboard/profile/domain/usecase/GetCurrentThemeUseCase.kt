package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.core.database.UserPreferencesDataSource
import com.example.greentasty.uikit.foundation.constants.ThemeMode
import kotlinx.coroutines.flow.first
import org.koin.core.annotation.Factory

@Factory
class GetCurrentThemeUseCase(
    private val userPreferencesDataSource: UserPreferencesDataSource
) : BaseUseCase<Unit, Result<ThemeMode>>() {

    override suspend fun execute(params: Unit): Result<ThemeMode> {
        return runCatching {
            userPreferencesDataSource.themeModeFlow.first()
        }
    }


}