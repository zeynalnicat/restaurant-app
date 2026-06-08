package com.example.register.data

import com.example.greentasty.core.common.BaseRepository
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
        return runCatching {
            safeCall {
                apiService.signUp(
                    firstName = firstName,
                    lastName = lastName,
                    email = email,
                    password = password
                )

                //if (response.data == null)  throw Exception("Registration failed: No tokens provided")
            }
        }.map { Unit }
    }

}