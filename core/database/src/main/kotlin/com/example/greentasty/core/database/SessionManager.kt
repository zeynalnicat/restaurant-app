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
        flow = tokenStorage.refreshTokenFlow,
        flow2 = userPreferencesDataSource.role,
        flow3 = userPreferencesDataSource.waiterUsername
    ) { token, role, waiterUsername ->
        val authorized = !token.isNullOrBlank()
        Session(
            token = token ?: "",
            role = if (authorized) role else AuthenticationRole.GUEST,
            waiterUsername = waiterUsername,
            isAuthorized = authorized
        )
    }
}