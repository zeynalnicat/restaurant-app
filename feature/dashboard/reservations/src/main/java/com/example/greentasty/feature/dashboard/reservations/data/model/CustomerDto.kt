package com.example.greentasty.feature.dashboard.reservations.data.model

import kotlinx.serialization.Serializable

@Serializable
data class CustomerDto(
    val id: String? = null,
    val firstName: String? = null,
    val lastName: String? = null,
    val email: String? = null,
)
