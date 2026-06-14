package com.upcycleconnect.app.data.api

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow

object SessionEvents {

    private val _events = MutableSharedFlow<SessionEvent>(extraBufferCapacity = 1)
    val events: SharedFlow<SessionEvent> = _events

    fun emit(event: SessionEvent) {
        _events.tryEmit(event)
    }
}

enum class SessionEvent {
    
    Unauthorized
}
