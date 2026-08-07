package com.example.greentasty.feature.dashboard.profile.data

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.database.SecureTokenStorage
import com.example.greentasty.core.database.data.network.ReservationDao
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.feature.dashboard.profile.data.mapper.toEntity
import com.example.greentasty.feature.dashboard.profile.data.mapper.toModel
import com.example.greentasty.feature.dashboard.profile.data.model.ProfileResponseModel
import com.example.greentasty.feature.dashboard.profile.data.network.local.ProfileDao
import com.example.greentasty.feature.dashboard.profile.data.network.remote.ProfileApi
import com.example.greentasty.feature.dashboard.profile.domain.model.ProfileModel
import com.example.greentasty.feature.dashboard.profile.domain.model.RequestEmailChangeModel
import com.example.greentasty.feature.dashboard.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.koin.core.annotation.Single

@Single
class ProfileRepositoryImpl(
    private val profileApi: ProfileApi,
    private val profileDao: ProfileDao,
    private val reservationDao: ReservationDao,
    private val secureTokenStorage: SecureTokenStorage,
) : BaseRepository(), ProfileRepository {


    override suspend fun getProfile(): Result<ProfileModel> {
        return safeResult {

            when (val response = profileApi.getProfile()) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(code = 500)
                }

                is NetworkResult.Success<ProfileResponseModel> -> {
                    response.data.toModel()
                }

            }


        }
    }


    override suspend fun changePassword(
        oldPassword: String, newPassword: String, confirmPassword: String
    ): Result<Unit> {
        return safeResult {
            val response = profileApi.changePassword(oldPassword, newPassword, confirmPassword)

            if (response.statusCode != 200) {
                throw AppException.HttpException(
                    code = response.statusCode,
                    errorBody = response.error?.message,
                    customUiText = if (response.error?.message == null) AppErrors.UNKNOWN_ERROR else null
                )
            }
        }
    }

    override suspend fun saveAccount(
        firstName: String,
        lastName: String,
        profileUri: String?
    ): Result<Unit> {
        return safeResult {
            val response = profileApi.saveAccountInfo(firstName, lastName, profileUri)

            if (response.statusCode != 200) {
                throw AppException.HttpException(
                    code = response.statusCode,
                    errorBody = response.error?.message,
                    customUiText = if (response.error?.message == null) AppErrors.UNKNOWN_ERROR else null
                )
            }
        }


    }

    override suspend fun signOut(): Result<Unit> {
        return safeResult {
            try {
                profileApi.signOut()
            } finally {
                secureTokenStorage.clear()
                reservationDao.deleteAllReservations()
            }
        }
    }

    override suspend fun requestEmailChange(email: String): Result<RequestEmailChangeModel> {
        return safeResult {
            when (val response = profileApi.requestEmailChange(email)) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message
                    )
                }

                is NetworkResult.Success -> {
                    response.data.toModel()
                }
            }
        }
    }

    override suspend fun verifyEmailChange(
        email: String,
        code: String
    ): Result<Unit> {
        return safeResult {
            when (val response = profileApi.verifyEmailChange(email, code)) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message
                    )
                }

                is NetworkResult.Success -> {
                    response.data
                }
            }
        }
    }

    override suspend fun saveProfileLocally(profile: ProfileModel): Result<Unit> {
        return safeResult {
            profileDao.insertProfile(profile.toEntity())
        }
    }

    override suspend fun getProfileFromLocal(): Result<Flow<ProfileModel?>> {
        return safeResult {
            profileDao.getProfile().map { it?.toModel() }
        }
    }

    override suspend fun updateProfileLocally(profile: ProfileModel): Result<Unit> {
        return safeResult {
            profileDao.updateProfile(profile.toEntity())
        }
    }

    override suspend fun removeProfileFromLocal(): Result<Unit> {
        return safeResult {
            profileDao.deleteProfile()
        }
    }
}

