package com.example.greentasty.feature.auth.login.data

import com.example.greentasty.core.database.TokenStorage
import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.toAuthenticationRole
import com.example.greentasty.core.database.UserPreferencesDataSource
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
            val networkResponse = response.body

            if (response.statusCode != 200) {
                throw AppException.HttpException(
                    code = response.statusCode,
                    errorBody = networkResponse.message,
                )
            }

            val loginData = networkResponse.data ?: throw AppException.HttpException(
                code = response.statusCode,
                errorBody = networkResponse.message,
            )

            val refreshToken = loginData.refreshToken ?: ""
            val idToken = loginData.idToken ?: ""

            if (refreshToken.isBlank() || idToken.isBlank()) {
                throw AppException.UnknownException(
                    Throwable(AppErrors.EMPTY_TOKEN)
                )
            }

            tokenStorage.saveRefreshToken(refreshToken)
            tokenStorage.saveIdToken(idToken)

            httpClient.clearTokens()

            val role = loginData.role.toAuthenticationRole()
            userPreferencesDataSource.setRole(role)

            if (role == AuthenticationRole.WAITER) {
                userPreferencesDataSource.setWaiterUsername(loginData.username)
                userPreferencesDataSource.setWaiterLocationId(loginData.locationId)
                userPreferencesDataSource.setLocationAddress(loginData.locationAddress)
            } else{
                userPreferencesDataSource.setWaiterUsername(null)
                userPreferencesDataSource.setWaiterLocationId(null)
                userPreferencesDataSource.setLocationAddress(null)
            } // clear in log-out
        }

    }

    override suspend fun loginAsGuest(): Result<Unit> {
        return safeResult {
            userPreferencesDataSource.setRole(AuthenticationRole.GUEST)
        }
    }
}
