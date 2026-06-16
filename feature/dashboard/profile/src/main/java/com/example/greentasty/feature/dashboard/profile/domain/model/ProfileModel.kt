package com.example.greentasty.feature.dashboard.profile.domain.model

data class ProfileModel(

    val firstName: String,
    val lastName: String,
    val email: String,
    val profileUri: String,
    val accountRole: AccountRole,
) {

    val fulName = "$firstName $lastName"

    companion object {

        val MOCK = ProfileModel(

            firstName = "Nijat",
            lastName = "Zeynalli",
            email = "william.henry.harrison@example-pet-store.com",
            profileUri = "",
            accountRole = AccountRole.CUSTOMER
        )

        val EMPTY = ProfileModel(
            firstName = "",
            lastName = "",
            email = "",
            profileUri = "",
            accountRole = AccountRole.CUSTOMER
        )
    }
}


enum class AccountRole(val title:String){
    CUSTOMER("Customer"),
    WAITER("Waiter")
}