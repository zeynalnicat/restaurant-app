package com.example.greentasty.core.network

import com.example.greentasty.core.common.ApiResponseWrapper
import com.example.greentasty.core.network.constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.koin.core.annotation.Single


@Single
class TokenApi(
    private val httpClient: HttpClient
) {

    suspend fun refresh(refreshToken: String): ApiResponseWrapper<RefreshTokenResponseModel> {
        val response = httpClient.post(ApiConstants.REFRESH_TOKEN) {
            setBody(mapOf("refreshToken" to refreshToken))
        }

        return if (response.status.value == 200) {
            ApiResponseWrapper(response.status.value, response.body())
        } else {
            ApiResponseWrapper(response.status.value, null)
        }
    }
}