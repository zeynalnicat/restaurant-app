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
        userPreferencesDataSource.role,
        userPreferencesDataSource.waiterUsername,
        userPreferencesDataSource.waiterLocationId,
        userPreferencesDataSource.locationAddress,
    ) { token, role, username, locationId, locationAddress ->
        val authorized = !token.isNullOrBlank()
        Session(
            token = token ?: "",
            role = if (authorized) role else AuthenticationRole.GUEST,
            waiterUsername = username,
            waiterLocationId = locationId,
            locationAddress = locationAddress,
            isAuthorized = authorized,
            authProvider = null
        )
    }.combine(
        userPreferencesDataSource.authProvider
    ) { session, authProvider ->
        session.copy(authProvider = authProvider)
    }


    suspend fun clearSession() {
        tokenStorage.clear()
        userPreferencesDataSource.setRole(AuthenticationRole.GUEST)
        userPreferencesDataSource.setWaiterUsername(null)
        userPreferencesDataSource.setWaiterLocationId(null)
    }
}
