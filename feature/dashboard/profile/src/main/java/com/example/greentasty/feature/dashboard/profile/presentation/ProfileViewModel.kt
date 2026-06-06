package com.example.greentasty.feature.dashboard.profile.presentation

import com.example.greentasty.core.common.BaseViewModel
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class ProfileViewModel: BaseViewModel<ProfileContract.State, ProfileContract.Intent, ProfileContract.Effect>(
    ProfileContract.State()) {

    override suspend fun handleIntent(intent: ProfileContract.Intent){

    }
}