package com.example.greentasty.feature.dashboard.profile.domain.model

data class ProfileModel(

    val id: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val profileUri: String,
) {

    val fulName = "$firstName $lastName"

    companion object {

        val MOCK = ProfileModel(
            id = "1",
            firstName = "Nijat",
            lastName = "Zeynalli",
            email = "william.henry.harrison@example-pet-store.com",
            profileUri = "",
        )

        val EMPTY = ProfileModel(
            id = "",
            firstName = "",
            lastName = "",
            email = "",
            profileUri = "",
        )
    }
}
