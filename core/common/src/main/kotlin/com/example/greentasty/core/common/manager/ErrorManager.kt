package com.example.greentasty.core.common.manager

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

object ErrorManager {

    private val _errorChannel = Channel<String>(Channel.BUFFERED)

    val errorFlow = _errorChannel.receiveAsFlow()

    suspend fun emitError(message: String) {
        _errorChannel.send(message)
    }
}
