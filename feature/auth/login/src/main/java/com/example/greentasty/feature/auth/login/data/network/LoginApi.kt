package com.example.greentasty.feature.auth.login.data.network

import com.example.greentasty.core.common.ApiResponseWrapper
import com.example.greentasty.core.common.model.ApiError
import com.example.greentasty.core.network.constants.ApiConstants
import com.example.greentasty.feature.auth.login.data.model.LoginResponseModel
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.isSuccess
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single


@Single
class
LoginApi(
    @Named("authClient") private val httpClient: HttpClient
) {

    suspend fun login(email: String, password: String): ApiResponseWrapper<LoginResponseModel> {
        val response = httpClient.post(ApiConstants.LOGIN) {
            setBody(mapOf("email" to email, "password" to password))
        }

        return if (response.status.isSuccess()) {
            ApiResponseWrapper(
                statusCode = response.status.value,
                body = response.body()
            )
        } else {
            ApiResponseWrapper(
                statusCode = response.status.value,
                error = runCatching {
                    response.body<ApiError>()
                }.getOrNull()
            )
        }

    }
}