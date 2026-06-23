package com.example.greentasty.core.database

import com.example.greentasty.core.common.AuthenticationRole
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import org.koin.core.annotation.Single

@Single
class SessionManager(
    private val tokenStorage: SecureTokenStorage,
    private val userPreferencesDataSource: UserPreferencesDataSource,
) {

    val session: Flow<Session> = combine(
        tokenStorage.refreshTokenFlow,
        userPreferencesDataSource.role
    ) { token, role ->
        Session(
            token = token ?: "",
            role = if (token.isNullOrBlank()) AuthenticationRole.GUEST else role,
            isAuthorized = !token.isNullOrBlank()
        )
    }
}