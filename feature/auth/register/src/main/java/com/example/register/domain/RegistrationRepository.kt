package com.example.register.domain

interface RegistrationRepository {
    suspend fun signUp(
        firstName: String,
        lastName: String,
        email: String,
        password: String
    ): Result<Unit>

    suspend fun confirmSignUp(
        email: String,
        confirmationCode: String
    ): Result<Unit>

    suspend fun resendVerificationCode(email: String): Result<ResendVerificationCodeResult>
}