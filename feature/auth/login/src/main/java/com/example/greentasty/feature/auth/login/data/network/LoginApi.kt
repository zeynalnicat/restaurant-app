package com.example.greentasty.feature.auth.login.data.network

import com.example.greentasty.core.common.ApiResult
import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.feature.auth.login.data.model.LoginResponseModel
import com.example.greentasty.core.network.constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single


@Single
class
LoginApi(
    @Named("authClient") private val httpClient: HttpClient
) {

    suspend fun login(email: String, password: String): ApiResult<NetworkResponseModel<LoginResponseModel>> {
        val response = httpClient.post(ApiConstants.LOGIN) {
            setBody(mapOf("email" to email, "password" to password))
        }

        return ApiResult(
            statusCode = response.status.value,
            body = response.body()
        )


    }
}