package com.example.greentasty.ui

import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.model.AuthProvider

sealed interface RootContract {


    sealed interface Intent: UiIntent{
        data object ClearError: Intent
        data object ClearSuccess: Intent
    }

    sealed interface Effect: UiEffect


    data class State(
        val isAuthorized: Boolean = false,
        val isChecking: Boolean = true,
        val role: AuthenticationRole = AuthenticationRole.GUEST,
        val token: String = "",
        val isLoading: Boolean = false,
        val error: UiText? = null,
        val success: UiText? = null,
        val authProvider: AuthProvider= AuthProvider.LOCAL
    ): UiState
}
