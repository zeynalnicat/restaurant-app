package com.example.greentasty.core.common

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

object LoadingManager {
    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private var loadingCount = 0

    fun showLoading() {
        loadingCount++
        _isLoading.update { true }
    }

    fun hideLoading() {
        loadingCount--
        if (loadingCount <= 0) {
            loadingCount = 0
            _isLoading.update { false }
        }
    }

    fun clearLoading(){
        loadingCount = 0
        _isLoading.update { false }
    }
}
