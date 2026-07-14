package com.example.greentasty.feature.dashboard.shared.data.model

import kotlinx.serialization.Serializable

@Serializable
data class FeedbackErrorDto(
    val message: String,
    val suggestions: List<String>? = null,
    val errors: Map<String, List<String>>? = null
)
