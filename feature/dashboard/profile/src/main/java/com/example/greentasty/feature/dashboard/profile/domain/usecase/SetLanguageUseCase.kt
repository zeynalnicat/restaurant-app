package com.example.greentasty.feature.dashboard.profile.domain.usecase

import com.example.greentasty.core.common.BaseUseCase
import com.example.greentasty.core.common.manager.LanguageManager
import com.example.greentasty.feature.dashboard.profile.domain.model.LanguageType
import org.koin.core.annotation.Factory

@Factory
class SetLanguageUseCase(
    private val languageManager: LanguageManager,
) : BaseUseCase<SetLanguageUseCase.Params, Unit>() {

    override suspend fun execute(params: Params) {
        languageManager.changeLanguage(params.languageType.abb)
    }


    data class Params(
        val languageType: LanguageType,
    )
}