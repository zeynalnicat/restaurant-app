package com.example.greentasty.feature.auth.login.data

import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.model.NetworkResult
import com.example.greentasty.core.common.toAuthenticationRole
import com.example.greentasty.core.database.TokenStorage
import com.example.greentasty.core.database.UserPreferencesDataSource
import com.example.greentasty.core.network.BaseRepository
import com.example.greentasty.core.network.clearTokens
import com.example.greentasty.feature.auth.login.data.network.LoginApi
import com.example.greentasty.feature.auth.login.domain.LoginError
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

            val loginResponse = when (val response = loginApi.login(email, password)) {
                is NetworkResult.Failure -> {

                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message,
                        identifier = response.identifier,
                        codeText = response.code,

                        )
                }

                is NetworkResult.Success -> {
                    response.data
                }
            }


            val refreshToken = loginResponse.refreshToken ?: ""
            val accessToken = loginResponse.accessToken ?: ""

            if (refreshToken.isBlank() || accessToken.isBlank()) {
                throw AppException.HttpException(
                    code = 403,
                    customUiText = AppErrors.EMPTY_TOKEN
                )
            }

            tokenStorage.saveRefreshToken(refreshToken)
            tokenStorage.saveAccessToken(accessToken)

            httpClient.clearTokens()

            val role = loginResponse.role.toAuthenticationRole()
            userPreferencesDataSource.setRole(role)
            userPreferencesDataSource.setAuthProvider(loginResponse.authProvider ?: "")


            if (role == AuthenticationRole.WAITER) {
                userPreferencesDataSource.setWaiterUsername(loginResponse.username)
                userPreferencesDataSource.setWaiterLocationId(loginResponse.locationId)
                userPreferencesDataSource.setLocationAddress(loginResponse.locationAddress)
            } else {
                userPreferencesDataSource.setWaiterUsername(null)
                userPreferencesDataSource.setWaiterLocationId(null)
                userPreferencesDataSource.setLocationAddress(null)
            }
        }.mapError { throwable ->
            when (throwable) {
                is AppException.HttpException -> throwable.toLoginError()
                else -> LoginError.Unknown(throwable.message)
            }
        }
    }


    override suspend fun loginAsGuest(): Result<Unit> {
        return safeResult {
            userPreferencesDataSource.setRole(AuthenticationRole.GUEST)
        }
    }

    override suspend fun loginWithGoogle(token: String): Result<Unit> {
        return safeResult {
            val loginResponse = when (val response = loginApi.loginWithGoogle(token)) {
                is NetworkResult.Failure -> {
                    throw AppException.HttpException(
                        code = response.statusCode ?: 500,
                        errorBody = response.message,
                        identifier = response.identifier
                    )
                }

                is NetworkResult.Success -> {
                    response.data
                }
            }

            val refreshToken = loginResponse.refreshToken ?: ""
            val accessToken = loginResponse.accessToken ?: ""

            if (refreshToken.isBlank() || accessToken.isBlank()) {
                throw AppException.HttpException(
                    code = 403,
                    customUiText = AppErrors.EMPTY_TOKEN
                )
            }

            tokenStorage.saveRefreshToken(refreshToken)
            tokenStorage.saveAccessToken(accessToken)

            httpClient.clearTokens()

            val role = loginResponse.role.toAuthenticationRole()
            userPreferencesDataSource.setRole(role)
            userPreferencesDataSource.setAuthProvider(loginResponse.authProvider ?: "GOOGLE")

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
}

// Helpers
private fun AppException.HttpException.toLoginError(): LoginError = when {
    codeText == "ACCOUNT_NOT_VERIFIED" -> LoginError.AccountNotVerified
    identifier == "INVALID_CREDENTIALS" -> LoginError.InvalidCredentials
    isInvalidEmail || isForbidden -> LoginError.InvalidEmail
    else -> LoginError.Unknown(errorBody)
}

inline fun <T> Result<T>.mapError(transform: (Throwable) -> Throwable): Result<T> =
    fold(
        onSuccess = { Result.success(it) },
        onFailure = { Result.failure(transform(it)) }
    )
