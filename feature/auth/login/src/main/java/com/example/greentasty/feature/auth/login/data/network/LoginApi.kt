package com.example.greentasty.feature.auth.login.data.network

import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.feature.auth.login.data.model.LoginResponseModel
import constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import org.koin.core.annotation.Single


@Single
class LoginApi(
    private val httpClient: HttpClient
) {

    suspend fun login(email: String, password: String): NetworkResponseModel<LoginResponseModel> {
        return httpClient.post(ApiConstants.LOGIN) {
            url {
                parameters.append("email", email)
                parameters.append("password", password)
            }
        }.body()

    }
}