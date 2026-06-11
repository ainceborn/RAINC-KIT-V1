package com.rainc.tools

import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class CommandQueue<T> : SharedFlow<T?> {
    private val flow: MutableSharedFlow<T?> = MutableSharedFlow<T?>(replay = 1, extraBufferCapacity = Int.MAX_VALUE).also { it.tryEmit(null) }
    private val mutex = Mutex()

    suspend fun send(command: T) {
        mutex.withLock {
            flow.first { it == null }
            flow.emit(command)
        }
    }

    fun handled(command: T?) {
        if (command == null) {
            flow.tryEmit(null)
            return
        }

        if (flow.replayCache.firstOrNull() !== command) return
        flow.tryEmit(null)
    }

    override val replayCache: List<T?>
        get() = flow.replayCache

    override suspend fun collect(collector: FlowCollector<T?>): Nothing {
        flow.collect(collector)
    }
}