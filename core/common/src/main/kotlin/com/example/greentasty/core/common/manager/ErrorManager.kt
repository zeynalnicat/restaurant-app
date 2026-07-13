package com.example.greentasty.core.common.manager

import com.example.greentasty.core.common.UiText
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

object ErrorManager {

    private val _errorChannel = Channel<UiText>(Channel.BUFFERED)

    val errorFlow = _errorChannel.receiveAsFlow()

    suspend fun emitError(message: UiText) {
        _errorChannel.send(message)
    }
}
