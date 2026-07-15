package com.example.greentasty.core.common

import com.example.greentasty.core.common.model.ApiError


@Deprecated("Use ApiResponseWrapper instead")
data class ApiResult<T> (
    val statusCode: Int,
    val body: T

)

data class ApiResponseWrapper<T>(
    val statusCode: Int,
    val body: T? = null,
    val error: ApiError? = null
)