package com.example.greentasty.feature.dashboard.profile.data

import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.profile.data.network.ProfileApi
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.domain.repository.ProfileRepository
import org.koin.core.annotation.Single

@Single
class ProfileRepositoryImpl(
    private val profileApi: ProfileApi
) : BaseRepository(), ProfileRepository {


    override suspend fun getProfile(): Result<ProfileModel> {
        TODO("Not yet implemented")
    }


    override suspend fun changePassword(password: String) {
        safeResult {
            profileApi.changePassword(password)

        }
    }

    override suspend fun saveAccount(
        firstName: String,
        lastName: String,
        profileUri: String
    ) {
        safeResult {
            profileApi.saveAccountInfo(firstName, lastName, profileUri)

        }
    }

}