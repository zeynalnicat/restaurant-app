package com.example.greentasty.uikit.components.providers

import androidx.compose.runtime.Composable
import com.example.greentasty.core.common.ComposableProvider

@Composable
fun MultiProvider(
    providers: List<ComposableProvider>,
    content: @Composable () -> Unit,
) {
    var current: @Composable () -> Unit = content

    for (provider in providers.asReversed()) {
        val next = current
        current = {
            provider.Content {
                next()
            }
        }
    }

    current()
}