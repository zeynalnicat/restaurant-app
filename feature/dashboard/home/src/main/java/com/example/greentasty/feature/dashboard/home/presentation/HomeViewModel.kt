package com.example.greentasty.feature.dashboard.home.presentation

import BaseViewModel
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class HomeViewModel : BaseViewModel<HomeContract.State, HomeContract.Intent, HomeContract.Effect>(
    HomeContract.State()
) {


    override suspend fun handleIntent(intent: HomeContract.Intent) {

    }


}