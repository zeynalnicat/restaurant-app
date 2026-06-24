package com.example.greentasty.core.database

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.greentasty.core.common.AuthenticationRole
import com.example.greentasty.core.common.toAuthenticationRole
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.koin.core.annotation.Single


@Single
class UserPreferencesDataSource(
    private val dataStore: DataStore<Preferences>
) {

    companion object {
        val ROLE_KEY = stringPreferencesKey("user_role")
        val WAITER_USERNAME_KEY = stringPreferencesKey("waiter_username")
    }

    val role: Flow<AuthenticationRole> = dataStore.data.map { prefs ->
        prefs[ROLE_KEY].toAuthenticationRole()
    }

    val waiterUsername: Flow<String> = dataStore.data.map { prefs ->
        prefs[WAITER_USERNAME_KEY] ?: ""
    }

    suspend fun setRole(role: AuthenticationRole) {
        dataStore.edit { prefs ->
            prefs[ROLE_KEY] = role.name
        }
    }

    suspend fun setWaiterUsername(name: String?) {
        dataStore.edit { prefs ->
            prefs[WAITER_USERNAME_KEY] = name ?: ""
        }
    }

}