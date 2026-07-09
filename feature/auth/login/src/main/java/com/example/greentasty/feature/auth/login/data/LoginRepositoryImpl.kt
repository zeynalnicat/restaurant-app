package com.example.greentasty.feature.auth.login.data

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.toAuthenticationRole
import com.example.greentasty.core.database.TokenStorage
import com.example.greentasty.core.database.UserPreferencesDataSource
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.core.network.clearTokens
import com.example.greentasty.feature.auth.login.data.network.LoginApi
import com.example.greentasty.feature.auth.login.domain.LoginRepository
import io.ktor.client.HttpClient
import org.koin.core.annotation.Single

@Single
class LoginRepositoryImpl(
    private val loginApi: LoginApi,
    private val tokenStorage: TokenStorage,
    private val userPreferencesDataSource: UserPreferencesDataSource,
    private val httpClient: HttpClient,
) : BaseRepository(), LoginRepository {

    override suspend fun login(email: String, password: String): Result<Unit> {
        return safeResult {

            val response = loginApi.login(email, password)


            if (response.statusCode !in (200..299)) {
                throw AppException.HttpException(
                    code = response.statusCode,
                )
            }


            val loginResponse = response.body
                ?: throw AppException.UnknownException(
                    Throwable(AppErrors.UNKNOWN_ERROR)
                )
            val refreshToken = loginResponse.refreshToken ?: ""
            val accessToken = loginResponse.accessToken ?: ""

            if (refreshToken.isBlank() || accessToken.isBlank()) {
                throw AppException.UnknownException(
                    Throwable(AppErrors.EMPTY_TOKEN)
                )
            }

            tokenStorage.saveRefreshToken(refreshToken)
            tokenStorage.saveAccessToken(accessToken)

            httpClient.clearTokens()

            val role = loginResponse.role.toAuthenticationRole()
            userPreferencesDataSource.setRole(role)

            if (role == AuthenticationRole.WAITER) {
                userPreferencesDataSource.setWaiterUsername(loginResponse.username)
                userPreferencesDataSource.setWaiterLocationId(loginResponse.locationId)
                userPreferencesDataSource.setLocationAddress(loginResponse.locationAddress)
            } else {
                userPreferencesDataSource.setWaiterUsername(null)
                userPreferencesDataSource.setWaiterLocationId(null)
                userPreferencesDataSource.setLocationAddress(null)
            }
        }
    }


    override suspend fun loginAsGuest(): Result<Unit> {
        return safeResult {
            userPreferencesDataSource.setRole(AuthenticationRole.GUEST)
        }
    }
}
