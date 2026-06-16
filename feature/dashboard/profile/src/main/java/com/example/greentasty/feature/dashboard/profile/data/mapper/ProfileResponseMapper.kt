package com.example.greentasty.feature.dashboard.profile.data.mapper

import com.example.greentasty.feature.dashboard.profile.data.model.ProfileResponseModel
import com.example.greentasty.feature.dashboard.profile.data.model.RoleDto
import com.example.greentasty.feature.dashboard.profile.domain.model.AccountRole
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel


fun ProfileResponseModel.toModel(): ProfileModel {
    return ProfileModel(

        firstName = this.firstName ?: "",
        lastName = this.lastName ?: "",
        email = this.email ?: "",
        profileUri = this.photo ?: "",
        accountRole = this.role?.toDomain() ?: AccountRole.CUSTOMER
    )
}

fun RoleDto.toDomain(): AccountRole {
    return when (this) {
        RoleDto.CUSTOMER -> AccountRole.CUSTOMER
        RoleDto.WAITER -> AccountRole.WAITER
    }


}