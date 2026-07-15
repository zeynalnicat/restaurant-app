package com.example.greentasty.core.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.greentasty.core.common.constants.AppErrors
import com.example.greentasty.core.common.manager.ErrorManager
import com.example.greentasty.core.common.manager.LoadingManager
import com.example.greentasty.core.common.manager.SuccessManager
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

abstract class
BaseViewModel<S : UiState, I : UiIntent, E : UiEffect>(initialState: S) :
    ViewModel() {

    val currentState: S get() = uiState.value
    private val _uiState: MutableStateFlow<S> = MutableStateFlow(initialState)
    val uiState: StateFlow<S> = _uiState.asStateFlow()

    private val _effect: Channel<E> = Channel(Channel.BUFFERED)
    val effect = _effect.receiveAsFlow()

    fun onIntent(intent: I) {
        viewModelScope.launch {
            try {
                handleIntent(intent)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                showError(message = e.message?.let { UiText.DynamicString(it) } ?: AppErrors.UNKNOWN_ERROR)
            }
        }
    }

    protected abstract suspend fun handleIntent(intent: I)

    // S.() -> any extension function of type S
    protected fun setState(reducer: S.() -> S) {
        _uiState.update { it.reducer() }
    }

    protected fun sendEffect(effect: E) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }

    protected suspend fun showError(message: UiText) {
        ErrorManager.emitError(message)
    }

    protected suspend fun showError(message: String) {
        ErrorManager.emitError(UiText.DynamicString(message))
    }

    protected suspend fun showSuccess(message: UiText) {
        SuccessManager.emitSuccess(message)
    }

    protected suspend fun showSuccess(message: String) {
        SuccessManager.emitSuccess(UiText.DynamicString(message))
    }

    protected fun showLoading() {
        LoadingManager.showLoading()
    }

    protected fun hideLoading() {
        LoadingManager.hideLoading()
    }

    override fun onCleared() {
        super.onCleared()
        LoadingManager.clearLoading()
    }

    // protected for safe usage only inside the ViewModel, not from outside
}
