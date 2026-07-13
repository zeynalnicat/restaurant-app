package com.example.greentasty.feature.dashboard.profile.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ProfileResponseModel(
    @SerialName("firstName")
    val firstName: String?=null,
    @SerialName("lastName")
    val lastName: String?=null,
    @SerialName("email")
    val email: String?=null,
    @SerialName("role")
    val role: RoleDto?=null,
    @SerialName("imageUrl")
    val photo:String?=null,
)



@Serializable
enum class RoleDto {
    CUSTOMER,
    WAITER
}
