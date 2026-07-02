package com.example.greentasty.core.database

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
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
        val WAITER_LOCATION_ID_KEY = stringPreferencesKey("waiter_location_id")
        val LOCATION_ADDRESS_KEY = stringPreferencesKey("location_address")

        val LANGUAGE = stringPreferencesKey("language")
    }

    val role: Flow<AuthenticationRole> = dataStore.data.map { prefs ->
        prefs[ROLE_KEY].toAuthenticationRole()
    }

    val waiterUsername: Flow<String> = dataStore.data.map { prefs ->
        prefs[WAITER_USERNAME_KEY] ?: ""
    }

    val waiterLocationId: Flow<String> = dataStore.data.map { prefs ->
        prefs[WAITER_LOCATION_ID_KEY] ?: ""
    }

    val locationAddress: Flow<String> = dataStore.data.map { prefs ->
        prefs[LOCATION_ADDRESS_KEY] ?: ""
    }

    val language: Flow<String> = dataStore.data.map { prefs ->
        prefs[LANGUAGE] ?: "en"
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

    suspend fun setWaiterLocationId(locationId: String?) {
        dataStore.edit { prefs ->
            prefs[WAITER_LOCATION_ID_KEY] = locationId ?: ""
        }
    }

    suspend fun setLocationAddress(address: String?) {
        dataStore.edit { prefs ->
            prefs[LOCATION_ADDRESS_KEY] = address ?: ""
        }
    }

    suspend fun setLanguage(language: String?) {
        dataStore.edit { prefs ->
            prefs[LANGUAGE] = language ?: ""
        }
    }

}