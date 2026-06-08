package com.example.greentasty.feature.auth.login.data

import android.util.Log
import com.example.greentasty.core.common.ApiResult
import com.example.greentasty.core.database.TokenStorage
import com.example.greentasty.core.common.AppException
import com.example.greentasty.core.common.BaseRepository
import com.example.greentasty.core.common.NetworkResponseModel
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.feature.auth.login.data.model.LoginResponseModel
import com.example.greentasty.feature.auth.login.data.network.LoginApi
import com.example.greentasty.feature.auth.login.domain.LoginRepository
import io.ktor.client.call.body
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess
import org.koin.core.annotation.Single


@Single
class LoginRepositoryImpl(
    private val loginApi: LoginApi,
    private val tokenStorage: TokenStorage
) : BaseRepository(), LoginRepository {

    override suspend fun login(email: String, password: String): Result<Unit> {
        return runCatching {

            safeCall {

                when(val response = loginApi.login(email, password)){
                    is ApiResult.Error -> {
                        throw AppException.HttpException(
                            code = response.statusCode,
                            cause = Throwable(response.message)
                        )
                    }
                    is ApiResult.Success<NetworkResponseModel<LoginResponseModel>> -> {
                        val accessToken = response.data.data?.accessToken
                        val refreshToken = response.data.data?.refreshToken

                        if(response.data.data == null){
                            throw AppException.HttpException(
                                code = response.statusCode,
                                errorBody = response.data.message,
                                cause = Throwable(response.data.message)
                            )
                        }

                        if (accessToken.isNullOrBlank() || refreshToken.isNullOrBlank()) {
                            throw AppException.UnknownException(
                                Throwable(AppErrors.EMPTY_TOKEN)
                            )
                        }

                        tokenStorage.saveRefreshToken(refreshToken)
                    }
                }


            }

        }
    }

}