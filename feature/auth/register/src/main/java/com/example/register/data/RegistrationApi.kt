package com.example.register.data

import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import org.koin.core.annotation.Single
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.koin.core.annotation.Named

@Single
class RegistrationApi(
    @Named("authClient")
    private val httpClient: HttpClient) {

    suspend fun signUp(
        firstName: String,
        lastName: String,
        email: String,
        password: String
    ): NetworkResponseModel<Unit> {
        return httpClient.post(ApiConstants.REGISTER) {
            setBody(
                RegistrationRequestDto(
                    firstName = firstName,
                    lastName = lastName,
                    email = email,
                    password = password
                )
            )
        }.body()
    }
}