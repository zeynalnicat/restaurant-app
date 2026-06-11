package com.example.greentasty.feature.dashboard.location.domain.model

data class LocationDetailModel(
    val id: String,
    val address: String,
    val name: String,
    val restaurantName: String,
    val description: String,
    val overallRating: Double,
    val imageUrl: String


){

    companion object {
        val empty = LocationDetailModel(
            id = "",
            address = "",
            name = "",
            restaurantName = "",
            description = "",
            overallRating = 0.0,
            imageUrl = ""
        )
    }
}

