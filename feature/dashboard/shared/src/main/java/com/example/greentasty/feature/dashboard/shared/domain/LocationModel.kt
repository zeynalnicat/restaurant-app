package com.example.greentasty.feature.dashboard.shared.domain

data class LocationModel(
    val id: String,
    val address: String,
    val name: String,
    val description: String,
    val totalCapacity: Int,
    val averageOccupancy: Double,
    val rating: Double,
    val imageUrl: String
) {

    companion object {

        val empty = LocationModel(
            id = "",
            address = "",
            name = "",
            description = "",
            totalCapacity = 0,
            averageOccupancy = 0.0,
            rating = 0.0,
            imageUrl = ""
        )
        val mock = LocationModel(
            id = "1",
            address = "Tbilisi, Georgia",
            name = "Restaurant Name",
            description = "Description of the restaurant",
            totalCapacity = 100,
            averageOccupancy = 50.0,
            rating = 4.0,
            imageUrl = "https://upload.wikimedia.org/wikipedia/commons/4/45/View_of_Tbilisi_from_Tabori_Church_2023-10-08-2.jpg"
        )
    }
}


