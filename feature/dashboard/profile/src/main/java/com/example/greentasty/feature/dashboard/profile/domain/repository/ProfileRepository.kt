package com.example.greentasty.feature.dashboard.profile.domain.repository

import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel

interface ProfileRepository {

    suspend fun getProfile(): Result<ProfileModel>

    suspend fun changePassword(password: String)

    suspend fun saveAccount(firstName: String, lastName: String, profileUri: String)
}