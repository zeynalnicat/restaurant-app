package com.example.greentasty.feature.auth.login.presentation

import UiEffect
import UiIntent
import UiState
import androidx.compose.ui.text.input.TextFieldValue

sealed interface LoginContract {


    sealed interface Intent : UiIntent {
        data class EmailChanged(val email: TextFieldValue) : Intent
        data class PasswordChanged(val password: TextFieldValue) : Intent

        data object Login : Intent

    }


    sealed interface Effect: UiEffect {

    }

    data class State(
        val email: TextFieldValue = TextFieldValue(),
        val password: TextFieldValue = TextFieldValue(),
        val emailFieldError: String = "",
        val passwordFieldError: String = "",
        val errorMessage: String? = null,
    ): UiState

}