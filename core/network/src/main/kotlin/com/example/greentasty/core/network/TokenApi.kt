package com.example.greentasty.core.network

import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.network.constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import org.koin.core.annotation.Single


@Single
class TokenApi(
    private val httpClient: HttpClient
) {

    suspend fun refresh(refreshToken: String): NetworkResult<RefreshTokenResponseModel> {
        val response = httpClient.post(ApiConstants.REFRESH_TOKEN) {
            setBody(mapOf("refreshToken" to refreshToken))
        }

        return response.toResult<RefreshTokenResponseModel>()

    }
}