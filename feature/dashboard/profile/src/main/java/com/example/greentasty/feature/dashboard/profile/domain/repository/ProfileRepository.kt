package com.example.greentasty.feature.dashboard.profile.domain.repository

import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel

interface ProfileRepository {

    suspend fun getProfile(): Result<ProfileModel>

    suspend fun changePassword(
        oldPassword: String,
        newPassword: String,
        confirmPassword: String
    ): Result<Unit>

    suspend fun saveAccount(firstName: String, lastName: String, profileUri: String?): Result<Unit>

    suspend fun signOut():Result<Unit>
}