package com.example.greentasty.feature.auth.login.presentation

import com.example.greentasty.core.common.UiEffect
import com.example.greentasty.core.common.UiIntent
import com.example.greentasty.core.common.UiState
import androidx.compose.ui.text.input.TextFieldValue
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.Strings
import com.example.validation.util.FieldValidator

sealed interface LoginContract {


    sealed interface Intent : UiIntent {
        data class EmailChanged(val email: String) : Intent
        data class PasswordChanged(val password: String) : Intent

        data object LoginAsGuest: Intent

        data object Login : Intent

    }


    sealed interface Effect : UiEffect {
        data object LoginError : Effect
        data object LoginSuccess : Effect

    }

    data class State(
        val email: String = "",
        val password: String = "",
        val emailFieldError: String = "",
        val passwordFieldError: String = "",
        val errorMessage: String = "",
        val isLoading: Boolean = false,
    ) : UiState {


    }

}