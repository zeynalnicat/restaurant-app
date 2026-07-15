package com.example.greentasty.core.common

import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

sealed interface UiText {
    data class DynamicString(val value: String) : UiText
    data class StringResource(@StringRes val resId: Int, val args: List<Any> = emptyList()) : UiText

    @Composable
    fun asString(): String {
        return when (this) {
            is DynamicString -> value
            is StringResource -> stringResource(resId, *args.toTypedArray())
        }
    }

    // For using outside @Composable (Viewmodel, UseCase...)
    fun asString(context: Context): String {
        return when (this) {
            is DynamicString -> value
            is StringResource -> context.getString(resId, *args.toTypedArray())
        }
    }

    fun isNotBlank(): Boolean {
        return when (this) {
            is DynamicString -> value.isNotBlank()
            is StringResource -> true
        }
    }

    fun isEmpty(): Boolean {
        return when (this) {
            is DynamicString -> value.isEmpty()
            is StringResource -> false
        }
    }

    fun ifEmpty(defaultValue: () -> UiText?): UiText? {
        return if (isEmpty()) defaultValue() else this
    }
}


fun String.ui(): UiText{
    return UiText.DynamicString(this)
}

fun Int.ui(): UiText {
    return UiText.StringResource(this)
}
