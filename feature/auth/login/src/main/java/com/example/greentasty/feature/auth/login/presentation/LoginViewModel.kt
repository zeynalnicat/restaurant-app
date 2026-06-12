package com.example.greentasty.feature.auth.login.presentation

import com.example.greentasty.core.common.BaseViewModel
import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.feature.auth.login.domain.usecase.LoginAsGuestUseCase
import com.example.greentasty.feature.auth.login.domain.usecase.LoginUseCase
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val loginAsUseCase: LoginAsGuestUseCase,
) :
    BaseViewModel<LoginContract.State, LoginContract.Intent, LoginContract.Effect>(LoginContract.State()) {


    override suspend fun handleIntent(intent: LoginContract.Intent) {
        when (intent) {
            is LoginContract.Intent.EmailChanged -> {
                setState { copy(email = intent.email, emailFieldError = "", errorMessage = "") }

            }

            is LoginContract.Intent.PasswordChanged -> {
                setState {
                    copy(
                        password = intent.password,
                        passwordFieldError = "",
                        errorMessage = ""
                    )
                }
            }

            LoginContract.Intent.Login -> {
                login()
            }

            LoginContract.Intent.LoginAsGuest -> {
                loginAsGuest()
            }
        }
    }

    private suspend fun login() {
        setState { copy(isLoading = true) }

        if (currentState.email.isEmpty()) {
            setState { copy(emailFieldError = AppErrors.emailRequired, isLoading = false) }

        }

        if (currentState.password.isEmpty()) {
            setState { copy(passwordFieldError = AppErrors.passwordRequired, isLoading = false) }
        }


        loginUseCase(
            LoginUseCase.Params(
                email = currentState.email,
                password = currentState.password
            )
        ).onSuccess {
            sendEffect(LoginContract.Effect.LoginSuccess)
            setState {
                copy(
                    errorMessage = "",
                    isLoading = false
                )
            }
        }.onFailure {
            setState {
                copy(
                    errorMessage = it.message ?: AppErrors.UNKNOWN_ERROR,
                    isLoading = false,
                )
            }
        }


    }

    private suspend fun loginAsGuest() {
        loginAsUseCase(Unit).onSuccess {
            sendEffect(LoginContract.Effect.LoginSuccess)
        }.onFailure {
            sendEffect(LoginContract.Effect.LoginError)
        }
    }


}