package com.example.greentasty.feature.auth.login.data.network

import com.example.greentasty.core.common.ApiResult
import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.feature.auth.login.data.model.LoginResponseModel
import constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.util.reflect.typeInfo
import kotlinx.serialization.builtins.serializer
import org.koin.core.annotation.Single


@Single
class LoginApi(
    private val httpClient: HttpClient
) {

    suspend fun login(email: String, password: String): ApiResult<NetworkResponseModel<LoginResponseModel>> {
        val response = httpClient.post(ApiConstants.LOGIN) {
            contentType(ContentType.Application.Json)
            setBody(mapOf("email" to email, "password" to password))
        }

        return try {
            val body = response.body<NetworkResponseModel<LoginResponseModel>>()

            ApiResult.Success(
                statusCode = response.status.value,
                data = body
            )
        } catch (e: Exception) {
            ApiResult.Error(
                statusCode = response.status.value,
                message = e.message
            )
        }

    }
}