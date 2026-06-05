package com.example.register.data

import com.example.register.domain.RegistrationRepository

class RegistrationRepositoryImpl : RegistrationRepository {

    override suspend fun createAccount(
        email: String,
        password: String,
        name: String
    ): Result<Unit> {
        TODO("Not yet implemented")
    }

}