package com.example.greentasty.core.network

import com.example.greentasty.core.common.model.ApiError
import com.example.greentasty.core.common.model.NetworkResult
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import io.ktor.http.isSuccess

suspend inline fun <reified T> HttpResponse.toResult(): NetworkResult<T> {
    return try {
        if (status.isSuccess()) {
            NetworkResult.Success(body())
        } else {
            val error = runCatching { body<ApiError>() }.getOrNull()
            NetworkResult.Failure(
                message = error?.message ?: "Unknown error",
                statusCode = status.value
            )
        }
    } catch (e: Exception) {
        NetworkResult.Failure(e.message ?: "Parsing error")
    }
}