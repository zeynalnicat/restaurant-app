package com.example.greentasty.feature.auth.login.domain

interface LoginRepository{

    suspend fun login(email: String, password: String): Result<Unit>

    suspend fun loginAsGuest():Result<Unit>

    suspend fun loginWithGoogle(token: String): Result<Unit>
}
