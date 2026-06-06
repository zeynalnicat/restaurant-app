package com.example.greentasty.feature.dashboard.home.presentation

import com.example.greentasty.core.common.BaseViewModel
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class HomeViewModel : BaseViewModel<HomeContract.State, HomeContract.Intent, HomeContract.Effect>(
    HomeContract.State()
) {


    override suspend fun handleIntent(intent: HomeContract.Intent) {

    }


}