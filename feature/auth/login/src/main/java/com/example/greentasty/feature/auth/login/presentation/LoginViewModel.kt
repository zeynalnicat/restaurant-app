package com.example.greentasty.feature.auth.login.presentation

import android.util.Log
import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.UiText
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.ui
import com.example.greentasty.feature.auth.login.domain.usecase.LoginAsGuestUseCase
import com.example.greentasty.feature.auth.login.domain.usecase.LoginUseCase
import com.example.greentasty.feature.auth.login.domain.usecase.LoginWithGoogleUseCase
import com.example.validation.model.ValidationStatus
import com.example.validation.util.FieldValidator
import com.example.validation.util.PasswordValidator
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class LoginViewModel(
    private val loginUseCase: LoginUseCase,
    private val loginAsUseCase: LoginAsGuestUseCase,
    private val loginWithGoogleUseCase: LoginWithGoogleUseCase
) :
    BaseViewModel<LoginContract.State, LoginContract.Intent, LoginContract.Effect>(LoginContract.State()) {


    override suspend fun handleIntent(intent: LoginContract.Intent) {
        when (intent) {
            is LoginContract.Intent.EmailChanged -> {
                val validateMail = FieldValidator.validateEmail(intent.email)
                val invalidEmail = if (validateMail == null) null else AppErrors.INVALID_EMAIL
                setState {
                    copy(
                        email = intent.email,
                        emailFieldError = invalidEmail,
                        errorMessage = null
                    )
                }

            }

            is LoginContract.Intent.PasswordChanged -> {
                setState {
                    copy(
                        password = intent.password,
                        passwordFieldError = null,
                        errorMessage = null
                    )
                }
            }

            LoginContract.Intent.Login -> {
                login()
            }

            LoginContract.Intent.LoginAsGuest -> {
                loginAsGuest()
            }
            LoginContract.Intent.LoginWithGoogle -> {
                sendEffect(LoginContract.Effect.LaunchGoogleLogin)
            }
            is LoginContract.Intent.GoogleTokenReceived -> {
                loginWithGoogle(intent.token)
            }

            is LoginContract.Intent.GoogleLoginFailed -> {
                setState {
                    copy(
                        errorMessage = UiText.DynamicString(intent.message),
                        isLoading = false
                    )
                }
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

        if (PasswordValidator.validate(currentState.password)
                .any { it.status != ValidationStatus.PASSED }
        ) {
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
                    errorMessage = null,
                    isLoading = false
                )
            }
        }.onFailure { error ->
            Log.d("exception", "about to log error")
            Log.e("exception", error.toString())
            when (error) {
                is AppException.HttpException -> {

                    if(error.codeText == "ACCOUNT_NOT_VERIFIED"){
                        sendEffect(LoginContract.Effect.NavigateToVerifyEmail(currentState.email))
                        return
                    }

                    when {
                        error.isInvalidEmail || error.isForbidden -> {
                            setState {
                                copy(
                                    emailFieldError = error.errorBody?.let { UiText.DynamicString(it) }
                                        ?: AppErrors.INVALID_EMAIL,
                                    isLoading = false
                                )
                            }
                        }

                        error.isUnauthorized -> {
                            if (error.identifier == "INVALID_CREDENTIALS") {
                                setState {
                                    copy(
                                        emailFieldError = error.errorBody?.let {
                                            UiText.DynamicString(
                                                it
                                            )
                                        } ?: AppErrors.incorrectEmailOrPassword,
                                        passwordFieldError = error.errorBody?.let {
                                            UiText.DynamicString(
                                                it
                                            )
                                        } ?: AppErrors.incorrectEmailOrPassword,
                                        isLoading = false
                                    )
                                }
                            }

                            else {
                                setState {
                                    copy(
                                        errorMessage = error.errorBody?.let { UiText.DynamicString(it) },
                                        isLoading = false
                                    )
                                }
                            }
                        }

                        else -> {
                            setState {
                                copy(
                                    errorMessage = error.errorBody?.let { UiText.DynamicString(it) }
                                        ?: AppErrors.UNKNOWN_ERROR,
                                    isLoading = false
                                )
                            }
                        }
                    }
                }

                else -> {
                    setState {
                        copy(
                            errorMessage = error.message?.let { UiText.DynamicString(it) }
                                ?: AppErrors.UNKNOWN_ERROR,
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

    private suspend fun loginWithGoogle(token: String) {
        setState { copy(isLoading = true) }
        loginWithGoogleUseCase(LoginWithGoogleUseCase.Params(token)).onSuccess {
            setState {
                copy(
                    errorMessage = null,
                    isLoading = false
                )
            }
            sendEffect(LoginContract.Effect.LoginSuccess)
        }.onFailure {
            setState {
                copy(
                    errorMessage = it.message?.ui() ?: AppErrors.UNKNOWN_ERROR,
                    isLoading = false
                )
            }
        }
    }

}