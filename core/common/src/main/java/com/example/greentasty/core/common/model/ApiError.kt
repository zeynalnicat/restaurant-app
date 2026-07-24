package com.example.greentasty.core.common.model

import kotlinx.serialization.Serializable

@Serializable
data class ApiError(
    val message: String,
    val identifier: String? = null,
    val errors: Map<String, List<String>>? = null,
    val code: String? = null
)