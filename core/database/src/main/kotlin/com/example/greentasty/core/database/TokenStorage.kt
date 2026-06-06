package com.example.greentasty.core.database

interface TokenStorage {
    suspend fun saveRefreshToken(token: String)
    suspend fun getRefreshToken(): String?
    suspend fun clear()
}