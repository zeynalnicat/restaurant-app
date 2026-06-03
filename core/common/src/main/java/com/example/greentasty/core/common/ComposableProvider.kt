package com.example.greentasty.core.common

import androidx.compose.runtime.Composable

interface ComposableProvider {
    @Composable
    fun Content(content: @Composable () -> Unit)
}
