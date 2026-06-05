package com.example.greentasty.feature.dashboard.profile.domain.repository

interface ProfileRepository {

    suspend fun changePassword(password: String)

    suspend fun saveAccount(firstName: String, lastName: String, profileUri: String)
}