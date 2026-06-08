package com.example.register.domain

interface RegistrationRepository {
    suspend fun signUp(
        firstName: String,
        lastName: String,
        email: String,
        password: String
    ): Result<Unit>
}