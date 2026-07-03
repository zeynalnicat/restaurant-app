package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.core.common.manager.LanguageManager
import org.koin.core.annotation.Factory

@Factory
class GetSelectedLanguageUseCase(
    private val languageManager: LanguageManager
) : BaseUseCase<Unit, Result<String>>() {
    override suspend fun execute(params: Unit): Result<String> {
        return runCatching {
            languageManager.getCurrentLanguage()
        }

    }

}