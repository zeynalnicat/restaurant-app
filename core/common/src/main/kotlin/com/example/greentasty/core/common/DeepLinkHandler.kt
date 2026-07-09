package com.example.greentasty.core.common

import android.content.Intent
import android.net.Uri
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import org.koin.core.annotation.Single

@Single
class DeepLinkHandler {

    private val _events = MutableSharedFlow<DeepLinkEvent>(
        replay = 1,
        extraBufferCapacity = 1,
        onBufferOverflow = BufferOverflow.DROP_OLDEST
    )
    val events: SharedFlow<DeepLinkEvent> = _events.asSharedFlow()

    /**
     * Call this from MainActivity's onCreate() and onNewIntent().
     */
    fun handleIntent(intent: Intent?) {
        val uri: Uri = intent?.data ?: return
        if (intent.action != Intent.ACTION_VIEW) return

        val event = DeepLinkParser.parse(uri)
        _events.tryEmit(event)
    }

    /**
     * Call this after the event has been consumed
     * to prevent re-triggering on config changes.
     */
    fun consumeEvent() {
        _events.resetReplayCache()
    }
}