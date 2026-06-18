package com.example.greentasty.ui

import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.BaseViewModel
import com.example.greentasty.core.common.manager.ErrorManager
import com.example.greentasty.core.common.manager.LoadingManager
import com.example.greentasty.core.common.manager.SuccessManager
import com.example.greentasty.core.database.SecureTokenStorage
import com.example.greentasty.core.database.UserPreferencesDataSource
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.android.annotation.KoinViewModel
import kotlin.time.Duration.Companion.milliseconds


@KoinViewModel
class RootViewModel(
    private val tokenStorage: SecureTokenStorage,
    private val userPreferencesDataSource: UserPreferencesDataSource,
) : BaseViewModel<RootContract.State, RootContract.Intent, RootContract.Effect>(
    RootContract.State()
) {

    private var errorJob: Job? = null
    private var successJob: Job? = null

    init {
        observeAuthState()
        observeLoadingState()
        observerRole()
        observeErrors()
        observeSuccess()
    }

    override suspend fun handleIntent(intent: RootContract.Intent) {
        when (intent) {
            RootContract.Intent.ClearError -> {
                clearError()
            }

            RootContract.Intent.ClearSuccess -> {
                clearSuccess()
            }
        }
    }


    private fun observeAuthState() {
        viewModelScope.launch {
            tokenStorage.refreshTokenFlow.collect { token ->
                setState {
                    copy(
                        token = token ?: "",
                        isAuthorized = !token.isNullOrBlank(),
                        isChecking = false
                    )
                }
            }
        }
    }

    private fun observerRole() {
        viewModelScope.launch {
            userPreferencesDataSource.role.collect { role ->
                setState { copy(role = role) }
            }
        }
    }

    private fun observeLoadingState() {
        viewModelScope.launch {
            LoadingManager.isLoading.collect { isLoading ->
                setState { copy(isLoading = isLoading) }
            }
        }

    }

    private fun observeErrors() {
        viewModelScope.launch {
            ErrorManager.errorFlow.collect { message ->
                onError(message)
            }
        }
    }

    private fun observeSuccess() {
        viewModelScope.launch {
            SuccessManager.successFlow.collect { message ->
                onSuccess(message)
            }
        }
    }

    private fun onError(message: String) {
        setState { copy(error = message) }

        errorJob?.cancel()

        errorJob = viewModelScope.launch {
            delay(3000.milliseconds)
            setState { copy(error = null) }
        }
    }

    private fun onSuccess(message: String) {
        setState { copy(success = message) }
        successJob?.cancel()
        successJob = viewModelScope.launch {
            delay(3000.milliseconds)
            setState { copy(success = null) }
        }
    }

    fun clearError() {
        errorJob?.cancel()
        setState { copy(error = null) }
    }

    fun clearSuccess() {
        successJob?.cancel()
        setState { copy(success = null) }
    }

}
