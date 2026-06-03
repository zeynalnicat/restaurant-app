package com.example.greentasty.feature.auth.login.presentation

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class LoginViewModel : ViewModel() {

    fun onIntent(intent: LoginContract.Event) {
        when (intent) {
            is LoginContract.Event.OnEmailChanged -> {
                _state.value = _state.value.copy(email = intent.email)
            }

            is LoginContract.Event.OnPasswordChanged -> {
                _state.value = _state.value.copy(password = intent.password)
            }
        }
    }

    private val _state = MutableStateFlow(LoginContract.State())

    val state = _state.asStateFlow()


}