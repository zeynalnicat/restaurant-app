package com.example.greentasty.feature.dashboard.profile.domain.repository

import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.domain.model.RequestEmailChangeModel
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {

    suspend fun getProfile(): Result<ProfileModel>

    suspend fun changePassword(
        oldPassword: String,
        newPassword: String,
        confirmPassword: String
    ): Result<Unit>

    suspend fun saveAccount(firstName: String, lastName: String, profileUri: String?): Result<Unit>

    suspend fun signOut(): Result<Unit>

    suspend fun requestEmailChange(email: String): Result<RequestEmailChangeModel>

    suspend fun verifyEmailChange(email: String, code: String): Result<Unit>

    suspend fun saveProfileLocally(profile: ProfileModel): Result<Unit>

    suspend fun getProfileFromLocal(): Result<Flow<ProfileModel?>>

    suspend fun updateProfileLocally(profile: ProfileModel): Result<Unit>

    suspend fun removeProfileFromLocal(): Result<Unit>

}