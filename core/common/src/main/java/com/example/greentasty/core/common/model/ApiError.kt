package com.example.greentasty.core.common.model

import kotlinx.serialization.Serializable

@Serializable
data class ApiError(
    val message: String,
    val errors: Map<String, List<String>>? = null
)