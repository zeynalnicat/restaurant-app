package com.example.greentasty.feature.dashboard.profile.data.model

import kotlinx.serialization.Serializable

@Serializable
data class UpdateProfileRequest(
    val firstName: String,
    val lastName: String,
    val imageBase64: String? = null
)