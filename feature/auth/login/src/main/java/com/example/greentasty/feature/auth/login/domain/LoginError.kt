package com.example.greentasty.feature.auth.login.domain

sealed class LoginError : Exception() {
    data object InvalidCredentials : LoginError()
    data object AccountNotVerified : LoginError()
    data object InvalidEmail : LoginError()
    data object Forbidden : LoginError()
    data class Unknown(val msg: String?) : LoginError()
}