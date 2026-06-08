package com.example.greentasty.ui

import android.util.Log
import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.database.SecureTokenStorage
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel


@KoinViewModel
class RootViewModel(
    private val tokenStorage: SecureTokenStorage
) : BaseViewModel<RootContract.State, RootContract.Intent, RootContract.Effect>(
    RootContract.State()
) {

    init {
        observeAuthState()
    }
    override suspend fun handleIntent(intent: RootContract.Intent) {

    }


    private fun observeAuthState() {
        viewModelScope.launch {
            tokenStorage.refreshTokenFlow.collect { token ->
                setState {
                    copy(
                        isAuthorized = !token.isNullOrBlank(),
                        isChecking = false)
                }
                Log.e("token", "token not found")
            }
        }
    }

}