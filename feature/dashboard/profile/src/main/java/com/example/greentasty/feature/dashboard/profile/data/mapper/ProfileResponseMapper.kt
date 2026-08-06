package com.example.greentasty.feature.dashboard.profile.data.mapper

import com.example.greentasty.feature.dashboard.profile.data.model.ProfileEntity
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


fun ProfileEntity.toModel(): ProfileModel {
    return ProfileModel(
        firstName = this.firstName,
        lastName = this.lastName,
        email = this.email,
        profileUri = this.imageBase64,
        accountRole = if (role == "Customer") AccountRole.CUSTOMER else AccountRole.WAITER

    )
}

fun ProfileModel.toEntity(): ProfileEntity {
    return ProfileEntity(
        firstName = this.firstName,
        lastName = this.lastName,
        email = this.email,
        imageBase64 = this.profileUri,
        role = this.accountRole.title,
    )
}