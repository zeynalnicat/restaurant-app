package com.example.greentasty.feature.auth.login.presentation

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.feature.auth.login.domain.usecase.LoginAsGuestUseCase
import com.example.greentasty.feature.auth.login.domain.usecase.LoginUseCase
import com.example.validation.model.ValidationStatus
import com.example.validation.util.FieldValidator
import com.example.validation.util.PasswordValidator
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
                val validateMail = FieldValidator.validateEmail(intent.email)
                val invalidEmail = if (validateMail == null) "" else AppErrors.INVALID_EMAIL
                setState {
                    copy(
                        email = intent.email,
                        emailFieldError = invalidEmail,
                        errorMessage = ""
                    )
                }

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
        showLoading()

        if (FieldValidator.validateEmail(currentState.email) != null) {
            setState { copy(emailFieldError = AppErrors.INVALID_EMAIL, isLoading = false) }
            hideLoading()
            return
        }

        if(PasswordValidator.validate(currentState.password).any { it.status != ValidationStatus.PASSED }){
            setState { copy(passwordFieldError = AppErrors.INVALID_PASSWORD, isLoading = false) }
            hideLoading()
            return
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

            when (it) {
                is AppException.HttpException -> {
                    when {
                        it.isInvalidEmail || it.isForbidden -> {
                            setState {
                                copy(
                                    emailFieldError = it.message,
                                    isLoading = false
                                )
                            }
                        }

                        it.isUnauthorized -> {
                            if (it.identifier == "INVALID_CREDENTIALS" || it.message == AppErrors.INVALID_WARNING) {
                                setState {
                                    copy(
                                        errorMessage = it.message,
                                        isLoading = false
                                    )
                                }
                            } else {
                                setState {
                                    copy(
                                        emailFieldError = AppErrors.incorrectEmailOrPassword,
                                        passwordFieldError = AppErrors.incorrectEmailOrPassword,
                                        isLoading = false
                                    )
                                }
                            }
                        }

                        else -> {
                            setState {
                                copy(
                                    emailFieldError = it.message,
                                    passwordFieldError = it.message,
                                    isLoading = false
                                )
                            }
                        }
                    }
                }

                else -> {
                    setState {
                        copy(
                            errorMessage = it.message ?: AppErrors.UNKNOWN_ERROR,
                            isLoading = false
                        )
                    }
                }
            }


        }
        hideLoading()


    }

    private suspend fun loginAsGuest() {
        loginAsUseCase(Unit).onSuccess {
            sendEffect(LoginContract.Effect.LoginSuccess)
        }.onFailure {
            sendEffect(LoginContract.Effect.LoginError)
        }
    }


}