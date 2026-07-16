package com.example.greentasty.core.common.model

sealed class NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>()
    data class Failure(
        val message: String,
        val statusCode: Int? = null,
        val identifier: String? = null,
        val code: String? = null,
        val suggestions: List<String>? = null // TODO: find a better place
    ) : NetworkResult<Nothing>()
}