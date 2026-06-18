package com.example.greentasty.core.common.manager

import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

object SuccessManager {

    private val _successChannel = Channel<String>()

    val successFlow = _successChannel.receiveAsFlow()

    suspend fun emitSuccess(message: String) {
        _successChannel.send(message)
    }
}