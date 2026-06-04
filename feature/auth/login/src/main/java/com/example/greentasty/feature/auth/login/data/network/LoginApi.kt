package com.example.greentasty.feature.auth.login.data.network

import NetworkResponseModel
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import org.koin.core.annotation.Single


@Single
class LoginApi(
    private val httpClient: HttpClient
) {

    suspend fun login(email: String, password: String): NetworkResponseModel<Unit>{
        return httpClient.get("").body()
    }
}