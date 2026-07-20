package com.example.greentasty.feature.auth.reset_password.presentation

import com.example.greentasty.core.common.BaseViewModel
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class ResetPasswordViewModel(

): BaseViewModel<ResetPasswordContract.State, ResetPasswordContract.Intent, ResetPasswordContract.Effect>(
    ResetPasswordContract.State()
){
    override suspend fun handleIntent(intent: ResetPasswordContract.Intent) {
         
    }

}