package com.example.greentasty.feature.auth.reset_password.injection

import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module


@Module
@ComponentScan("com.example.greentasty.feature.auth.login.data.network", "com.example.greentasty.feature.auth.reset_password")
class ResetPasswordModule