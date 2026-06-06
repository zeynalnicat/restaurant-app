package com.example.greentasty.feature.auth.login.data

import com.example.greentasty.core.database.TokenStorage
import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.BaseRepository
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.feature.auth.login.data.network.LoginApi
import com.example.greentasty.feature.auth.login.domain.LoginRepository
import org.koin.core.annotation.Single


@Single
class LoginRepositoryImpl(
    private val loginApi: LoginApi,
    private val tokenStorage: TokenStorage
) : BaseRepository(), LoginRepository {

    override suspend fun login(email: String, password: String): Result<Unit> {
        return try {
            safeCall {

                val response = loginApi.login(email, password)

                val data = response.data
                    ?: throw AppException.UnknownException(
                        cause = Throwable(AppErrors.emptyLoginResponse)
                    )

                val accessToken = data.accessToken
                val refreshToken = data.refreshToken

                if (accessToken.isNullOrBlank() || refreshToken.isNullOrBlank()) {
                    throw AppException.UnknownException(
                        cause = Throwable(AppErrors.EMPTY_TOKEN)
                    )
                }

                tokenStorage.saveRefreshToken(refreshToken)
                Result.success(Unit)
            }
        } catch (e: Exception) {
            Result.failure(e)

        }
    }

}