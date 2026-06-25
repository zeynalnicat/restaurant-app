package com.example.greentasty.feature.dashboard.profile.data.model

import kotlinx.serialization.Serializable

@Serializable
data class UpdatePasswordRequestModel(

    val oldPassword: String,

    val newPassword: String,

    val confirmNewPassword: String
)
