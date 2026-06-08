package com.example.greentasty.core.common

data class ApiResult<T> (
    val statusCode: Int,
    val body:T
)