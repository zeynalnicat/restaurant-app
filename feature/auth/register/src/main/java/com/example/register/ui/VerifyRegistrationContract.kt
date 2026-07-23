package com.example.register.ui

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState

sealed interface VerifyRegistrationContract {

    sealed interface Event : UiIntent {
        data class CodeChanged(val value: String) : Event
        data object OnResendClicked : Event
        data object OnContinueClicked : Event
    }

    data class State(
        val email: String = "",
        val code: String = "",
        val resendAfterSeconds: Int = 0
    ) : UiState {
        val isContinueEnabled: Boolean get() = code.isNotBlank()
        val isResendEnabled: Boolean get() = resendAfterSeconds == 0
    }

    sealed interface Effect : UiEffect {
        data object NavigateToLogin : Effect
    }
}
