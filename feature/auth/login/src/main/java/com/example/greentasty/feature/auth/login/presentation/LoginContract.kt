package com.example.greentasty.feature.auth.login.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import com.example.greentasty.core.common.UiText

sealed interface LoginContract {


    sealed interface Intent : UiIntent {
        data class EmailChanged(val email: String) : Intent
        data class PasswordChanged(val password: String) : Intent

        data object LoginAsGuest: Intent

        data object Login : Intent

        data object LoginWithGoogle : Intent
        data class GoogleTokenReceived(val token: String) : Intent
        data class GoogleLoginFailed(val message: String) : Intent
    }


    sealed interface Effect : UiEffect {
        data object LoginError : Effect
        data object LoginSuccess : Effect
        data object LaunchGoogleLogin : Effect
        data class NavigateToVerifyEmail(val email:String): Effect
    }

    data class State(
        val email: String = "",
        val password: String = "",
        val emailFieldError: UiText? = null,
        val passwordFieldError: UiText? = null,
        val isEmailValid: Boolean = false,
        val errorMessage: UiText? = null,
        val isLoading: Boolean = false,
    ) : UiState {


    }

}