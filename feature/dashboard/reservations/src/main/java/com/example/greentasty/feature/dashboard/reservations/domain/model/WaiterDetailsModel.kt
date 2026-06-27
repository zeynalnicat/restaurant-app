package com.example.greentasty.feature.dashboard.reservations.domain.model

data class WaiterDetailsModel(
    val waiterId: String,
    val firstName: String,
    val lastName: String,
    val imageUrl: String,
    val rating: Double,
){
    companion object {
        val EMPTY = WaiterDetailsModel(
            waiterId = "",
            firstName = "",
            lastName = "",
            imageUrl = "",
            rating = 0.0
        )
    }
}
