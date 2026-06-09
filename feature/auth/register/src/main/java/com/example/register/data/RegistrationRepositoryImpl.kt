package com.example.register.data

import com.example.greentasty.core.network.BaseRepository
import com.example.register.domain.RegistrationRepository
import org.koin.core.annotation.Single

@Single
class RegistrationRepositoryImpl(
    private val apiService: RegistrationApi
) : BaseRepository(), RegistrationRepository {

    override suspend fun signUp(
        firstName: String,
        lastName: String,
        email: String,
        password: String
    ): Result<Unit> {
        return safeResult {
            apiService.signUp(
                firstName,
                lastName,
                email,
                password
            )
        }.map { it.message.orEmpty() }
    }

}