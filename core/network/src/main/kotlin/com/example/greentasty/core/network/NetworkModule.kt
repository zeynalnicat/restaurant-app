package com.example.greentasty.core.network

import android.content.Context
import android.util.Log
import com.chuckerteam.chucker.api.ChuckerInterceptor
import com.example.greentasty.core.database.LanguageManager
import com.example.greentasty.core.database.SecureTokenStorage
import com.example.greentasty.core.database.SessionManager
import com.example.greentasty.core.network.constants.ApiConstants
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.DefaultRequest
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.URLProtocol
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module
import org.koin.core.annotation.Named
import org.koin.core.annotation.Single

@ComponentScan("com.example.greentasty.core.network")
@Module
class NetworkModule {

    @Single
    @Named("authClient")
    fun provideAuthClient(context: Context, languageManager: LanguageManager): HttpClient {
        return HttpClient(OkHttp) {
            engine {
                preconfigured = OkHttpClient.Builder()
                    .addInterceptor(
                        ChuckerInterceptor.Builder(context)
                            .redactHeaders("Authorization")
                            .build()
                    )
                    .build()
            }
            expectSuccess = false

            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                    }
                )
            }

            install(HttpTimeout) {
                requestTimeoutMillis = 15000
                connectTimeoutMillis = 15000
            }

            install(Logging) {
                level = if (BuildConfig.DEBUG) LogLevel.ALL else LogLevel.INFO
                logger = object : Logger {
                    override fun log(message: String) {
                        Log.d("Ktor", message)
                    }
                }
            }

            install(DefaultRequest) {
                contentType(ContentType.Application.Json)
                header(HttpHeaders.AcceptLanguage, languageManager.getCurrentLanguage())
                url {
                    protocol = URLProtocol.HTTPS
                    host = ApiConstants.HOST
                }
            }
        }
    }

    @Single
    fun provideTokenApi(
        @Named("authClient") client: HttpClient
    ): TokenApi {
        return TokenApi(client)
    }

    @Single
    fun provideHttpClient(
        context: Context,
        sessionManager: SessionManager,
        tokenStorage: SecureTokenStorage,
        tokenApi: TokenApi,
        languageManager: LanguageManager
    ): HttpClient {

        return HttpClient(OkHttp) {
            engine {
                preconfigured = OkHttpClient.Builder()
                    .addInterceptor(
                        ChuckerInterceptor.Builder(context)
                            .redactHeaders("Authorization")
                            .build()
                    )
                    .build()
            }

            expectSuccess = false

            install(ContentNegotiation) {
                json(
                    Json {
                        prettyPrint = true
                        isLenient = true
                        ignoreUnknownKeys = true
                    }
                )
            }

            install(Auth) {
                bearer {

                    loadTokens {
                        val access = tokenStorage.getAccessToken()
                        val refresh = tokenStorage.getRefreshToken()

                        if (access != null && refresh != null) {
                            BearerTokens(access, refresh)
                        } else null
                    }

                    refreshTokens {

                        val oldRefreshToken =
                            tokenStorage.getRefreshToken()
                                ?: return@refreshTokens null

                        val currentAccessToken = tokenStorage.getAccessToken()
                        if (currentAccessToken != null && oldTokens?.accessToken != currentAccessToken) {
                            return@refreshTokens BearerTokens(currentAccessToken, oldRefreshToken)
                        }

                        try {
                            val response = tokenApi.refresh(oldRefreshToken)
//
//                            if (response.statusCode == 401) {
//                                sessionManager.clearSession()
//                                return@refreshTokens null
//                            }

                            val data = response.body ?: run {
//                                sessionManager.clearSession()
                                return@refreshTokens null
                            }

                            val newAccessToken =
                                data.accessToken ?: run {
                                    sessionManager.clearSession()
                                    return@refreshTokens null
                                }
                            val newRefreshToken = data.refreshToken ?: run {
                                sessionManager.clearSession()
                                return@refreshTokens null
                            }
                            
                            tokenStorage.saveAccessToken(newAccessToken)
                            tokenStorage.saveRefreshToken(newRefreshToken)
                            BearerTokens(
                                accessToken = newAccessToken,
                                refreshToken = newRefreshToken
                            )


                        } catch (e: Exception) {
                            sessionManager.clearSession()
                            null
                        }
                    }
                }
            }

            install(HttpTimeout) {
                requestTimeoutMillis = 15000
                connectTimeoutMillis = 15000
            }

            install(Logging) {
                level = if (BuildConfig.DEBUG) LogLevel.ALL else LogLevel.INFO
                logger = object : Logger {
                    override fun log(message: String) {
                        Log.d("Ktor", message)
                    }
                }
            }

            install(DefaultRequest) {
                contentType(ContentType.Application.Json)
                header(HttpHeaders.AcceptLanguage,languageManager.getCurrentLanguage())
                url {
                    protocol = URLProtocol.HTTPS
                    host = ApiConstants.HOST
                }
            }
        }
    }
}