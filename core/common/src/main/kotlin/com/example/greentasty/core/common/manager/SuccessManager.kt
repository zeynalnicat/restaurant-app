package com.example.greentasty.core.common.manager

import com.example.greentasty.core.common.UiText
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.receiveAsFlow

object SuccessManager {

    private val _successChannel = Channel<UiText>(Channel.BUFFERED)

    val successFlow = _successChannel.receiveAsFlow()

    suspend fun emitSuccess(message: UiText) {
        _successChannel.send(message)
    }
}