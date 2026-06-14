package com.example.greentasty.core.database

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.koin.core.annotation.Single


val Context.dataStore by preferencesDataStore(name = "secure_prefs")


@Single
class SecureTokenStorage(
    private val context: Context,
    private val cryptoManager: CryptoManager
) : TokenStorage {

    private val REFRESH_TOKEN = stringPreferencesKey("refresh_token")
    private val ACCESS_TOKEN = stringPreferencesKey("access_token")
    private val ID_TOKEN = stringPreferencesKey("id_token")

    val refreshTokenFlow: Flow<String?> = context.dataStore.data
        .map { prefs ->
            val encrypted = prefs[REFRESH_TOKEN]
            if (encrypted == null) null else cryptoManager.decrypt(encrypted)
        }

    val accessTokenFlow: Flow<String?> = context.dataStore.data
        .map { prefs ->
            val encrypted = prefs[ACCESS_TOKEN]
            if (encrypted == null) null else cryptoManager.decrypt(encrypted)
        }

    val idTokenFlow: Flow<String?> = context.dataStore.data
        .map { prefs ->
            val encrypted = prefs[ID_TOKEN]
            if (encrypted == null) null else cryptoManager.decrypt(encrypted)
        }

    override suspend fun saveRefreshToken(token: String) {
        val encrypted = cryptoManager.encrypt(token)

        context.dataStore.edit { prefs ->
            prefs[REFRESH_TOKEN] = encrypted
        }
    }

    override suspend fun getRefreshToken(): String? {
        val prefs = context.dataStore.data.first()
        val encrypted = prefs[REFRESH_TOKEN] ?: return null

        return cryptoManager.decrypt(encrypted)
    }

    override suspend fun saveAccessToken(token: String) {
        val encrypted = cryptoManager.encrypt(token)

        context.dataStore.edit { prefs ->
            prefs[ACCESS_TOKEN] = encrypted
        }
    }

    override suspend fun getAccessToken(): String? {
        val prefs = context.dataStore.data.first()
        val encrypted = prefs[ACCESS_TOKEN] ?: return null

        return cryptoManager.decrypt(encrypted)
    }

    override suspend fun saveIdToken(token: String) {
        val encrypted = cryptoManager.encrypt(token)

        context.dataStore.edit { prefs ->
            prefs[ID_TOKEN] = encrypted
        }
    }

    override suspend fun getIdToken(): String? {
        val prefs = context.dataStore.data.first()
        val encrypted = prefs[ID_TOKEN] ?: return null

        return cryptoManager.decrypt(encrypted)
    }

    override suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }
}