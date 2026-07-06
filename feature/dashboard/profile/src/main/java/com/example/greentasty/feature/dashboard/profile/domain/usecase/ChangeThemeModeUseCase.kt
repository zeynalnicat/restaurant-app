package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.core.database.UserPreferencesDataSource
import com.example.greentasty.uikit.foundation.constants.ThemeMode
import org.koin.core.annotation.Factory

@Factory
class ChangeThemeModeUseCase(
    private val userPreferencesDataSource: UserPreferencesDataSource
) : BaseUseCase<ChangeThemeModeUseCase.Params, Unit>() {


    override suspend fun execute(params: Params) {
        userPreferencesDataSource.setThemeMode(params.themeMode)
    }


    data class Params(
        val themeMode: ThemeMode
    )


}