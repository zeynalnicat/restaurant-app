package com.example.greentasty.core.common

sealed class ApiResult<out T> {
    data class Success<T>(
        val statusCode: Int,
        val data: T
    ) : ApiResult<T>()

    data class Error(
        val statusCode: Int,
        val message: String?
    ) : ApiResult<Nothing>()
}