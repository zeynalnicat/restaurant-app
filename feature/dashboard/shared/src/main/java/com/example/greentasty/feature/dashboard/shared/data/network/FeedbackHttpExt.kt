package com.example.greentasty.feature.dashboard.shared.data.network

import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.feature.dashboard.shared.data.model.FeedbackErrorDto
import io.ktor.client.call.body
import io.ktor.client.plugins.ResponseException
import io.ktor.client.statement.HttpResponse
import io.ktor.http.isSuccess

suspend fun HttpResponse.toFeedbackSubmitResult(): NetworkResult<Unit> {
    return try {
        if (status.isSuccess()) {
            NetworkResult.Success(Unit)
        } else {
            val error = runCatching { body<FeedbackErrorDto>() }.getOrNull()
            NetworkResult.Failure(
                message = error?.message ?: "Unknown error",
                statusCode = status.value,
                suggestions = error?.suggestions
            )
        }
    } catch (e: Exception) {
        val statusCode = (e as? ResponseException)?.response?.status?.value
        NetworkResult.Failure(
            message = e.message ?: "Parsing error",
            statusCode = statusCode
        )
    }
}
