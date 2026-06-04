package com.example.greentasty.feature.auth.login.data

import BaseRepository
import com.example.greentasty.feature.auth.login.data.network.LoginApi
import com.example.greentasty.feature.auth.login.domain.LoginRepository
import org.koin.core.annotation.Single


@Single
class LoginRepositoryImpl(
    private val loginApi: LoginApi
): BaseRepository(), LoginRepository {

    override suspend fun login(
        email: String,
        password: String
    ){

    }

}