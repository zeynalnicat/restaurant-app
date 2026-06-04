package com.example.greentasty.feature.auth.login.presentation

import BaseViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.greentasty.feature.auth.login.domain.usecase.LoginUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class LoginViewModel(
    private val loginUseCase: LoginUseCase
) :
    BaseViewModel<LoginContract.State, LoginContract.Intent, LoginContract.Effect>(LoginContract.State()) {


    private val _state = MutableStateFlow(LoginContract.State())

    val state = _state.asStateFlow()
    override suspend fun handleIntent(intent: LoginContract.Intent) {
        when (intent) {
            is LoginContract.Intent.EmailChanged -> {
                _state.value = _state.value.copy(email = intent.email)
            }

            is LoginContract.Intent.PasswordChanged -> {
                _state.value = _state.value.copy(password = intent.password)
            }

            LoginContract.Intent.Login -> {
                login()
            }
        }
    }


    private fun login() {
        viewModelScope.launch {
            loginUseCase(
                LoginUseCase.Params(
                    email = _state.value.email.text,
                    password = _state.value.password.text
                )
            )
        }
    }


}