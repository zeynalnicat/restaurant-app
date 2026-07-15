package com.example.greentasty.core.network

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.model.ApiError
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ResponseException
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.CancellationException
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json
import java.io.IOException
import java.net.SocketTimeoutException

abstract class BaseRepository {

    protected suspend fun <T> safeCall(block: suspend () -> T): T {
        return try {
            block()
        } catch (e: CancellationException) {
            throw e
        } catch (e: AppException) {
            throw e
        } catch (e: ResponseException) {
            val statusCode = e.response.status.value
            val errorBody = try {
                e.response.bodyAsText()
            } catch (_: Exception) {
                null
            }
            throw AppException.HttpException(
                code = statusCode,
                errorBody = parseErrorMessage(errorBody),
                cause = e
            )
        } catch (e: SerializationException) {
            throw AppException.SerializationException(cause = e)
        } catch (e: SocketTimeoutException) {
            throw AppException.TimeoutException(
                timeoutType = AppException.TimeoutException.TimeoutType.SOCKET,
                cause = e
            )
        } catch (e: HttpRequestTimeoutException) {
            throw AppException.TimeoutException(
                timeoutType = AppException.TimeoutException.TimeoutType.REQUEST,
                cause = e
            )
        } catch (e: IOException) {
            throw AppException.NoInternetException(cause = e)
        } catch (e: AppException) {
            throw e
        } catch (e: Exception) {
            throw AppException.UnknownException(cause = e)
        }
    }

    private fun parseErrorMessage(errorBody: String?): String? {
        if (errorBody == null) return null
        return try {
            Json.decodeFromString<ApiError>(errorBody).message
        } catch (_: Exception) {
            try {

                val map = Json.decodeFromString<Map<String, String>>(errorBody)
                map["message"]
            } catch (_: Exception) {
                null
            }
        }
    }

    protected suspend fun <T> safeResult(block: suspend () -> T): Result<T> {
        return try {
            Result.success(safeCall { block() })
        } catch (e: CancellationException) {
            throw e
        } catch (e: AppException) {
            Result.failure(e)
        } catch (e: Exception) {
            Result.failure(AppException.UnknownException(cause = e))
        }
    }
}
