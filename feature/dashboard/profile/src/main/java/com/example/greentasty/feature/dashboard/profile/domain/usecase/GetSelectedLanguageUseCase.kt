package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.core.database.UserPreferencesDataSource
import kotlinx.coroutines.flow.first
import org.koin.core.annotation.Factory

@Factory
class GetSelectedLanguageUseCase(
    private val userPreferencesDataSource: UserPreferencesDataSource
) : BaseUseCase<Unit, Result<String>>() {
    override suspend fun execute(params: Unit): Result<String> {
        return runCatching {
            userPreferencesDataSource.language.first()
        }

    }

}