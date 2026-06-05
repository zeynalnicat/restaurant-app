package com.example.greentasty.feature.auth.login.presentation

import com.example.greentasty.core.common.BaseViewModel
import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.feature.auth.login.domain.usecase.LoginUseCase
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class LoginViewModel(
    private val loginUseCase: LoginUseCase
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
        }
    }

    private fun login() {

        if (currentState.email.text.isEmpty()) {
            setState { copy(emailFieldError = AppErrors.emailRequired) }

        }

        if (currentState.password.text.isEmpty()) {
            setState { copy(passwordFieldError = AppErrors.passwordRequired) }
        }


        viewModelScope.launch {
            loginUseCase(
                LoginUseCase.Params(
                    email = currentState.email.text,
                    password = currentState.password.text
                )
            ).onSuccess {
                setState {
                    copy(
                        errorMessage = AppErrors.UNKNOWN_ERROR
                    )
                }
                sendEffect(LoginContract.Effect.LoginSuccess)
            }.onFailure {
                setState {
                    copy(
                        errorMessage = it.message ?: AppErrors.UNKNOWN_ERROR
                    )
                }
            }


        }


    }


}