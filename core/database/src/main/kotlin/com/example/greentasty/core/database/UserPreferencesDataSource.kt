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
    }

    val role: Flow<AuthenticationRole> = dataStore.data.map { prefs ->
        prefs[ROLE_KEY].toAuthenticationRole()
    }

    suspend fun setRole(role: AuthenticationRole) {
        dataStore.edit { prefs ->
            prefs[ROLE_KEY] = role.name
        }
    }

}