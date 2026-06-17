package com.example.greentasty.core.common.manager

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.concurrent.atomic.AtomicInteger

object LoadingManager {
    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private var loadingCount: AtomicInteger = AtomicInteger(0)

    fun showLoading() {
        loadingCount = AtomicInteger(loadingCount.get() + 1)
        _isLoading.update { true }
    }

    fun hideLoading() {
        loadingCount = AtomicInteger(loadingCount.get() - 1)
        if (loadingCount.get() <=0) {
            loadingCount = AtomicInteger(0)
            _isLoading.update { false }
        }
    }

    fun clearLoading(){
        loadingCount = AtomicInteger(0)
        _isLoading.update { false }
    }
}