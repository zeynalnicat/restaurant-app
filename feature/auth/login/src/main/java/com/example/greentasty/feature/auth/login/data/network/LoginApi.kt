package com.example.greentasty.feature.auth.login.data.network

import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.core.network.toResult
import com.example.greentasty.feature.auth.login.data.model.LoginResponseModel
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single


@Single
class LoginApi(
    @Named("authClient") private val httpClient: HttpClient
) {

    suspend fun login(email: String, password: String): NetworkResult<LoginResponseModel> {
        return httpClient.post(ApiConstants.LOGIN) {
            setBody(mapOf("email" to email, "password" to password))
        }.toResult()
    }

    suspend fun loginWithGoogle(token: String): NetworkResult<LoginResponseModel> {
        return httpClient.post(
            ApiConstants.GOOGLE_LOGIN
        ) {
            setBody(mapOf("token" to token))
        }.toResult()
    }
}