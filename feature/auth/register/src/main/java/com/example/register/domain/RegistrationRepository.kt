package com.example.register.domain

interface RegistrationRepository {

    suspend fun createAccount(
        email: String,
        password: String,
        name: String
    ): Result<Unit>
}