package com.example.greentasty.feature.dashboard.reservations.domain.model

data class CustomerModel(
    val id: String,
    val firstName: String,
    val lastName: String,
    val email: String,
) {
    val fullName: String get() = "$firstName $lastName"
}
