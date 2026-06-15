package com.example.greentasty.core.database

interface TokenStorage {
    suspend fun saveRefreshToken(token: String)

    suspend fun saveIdToken(token:String)

    suspend fun getIdToken():String?

    suspend fun getRefreshToken(): String?
    suspend fun saveAccessToken(token: String)
    suspend fun getAccessToken(): String?
    suspend fun saveIdToken(token: String)
    suspend fun getIdToken(): String?
    suspend fun clear()
}