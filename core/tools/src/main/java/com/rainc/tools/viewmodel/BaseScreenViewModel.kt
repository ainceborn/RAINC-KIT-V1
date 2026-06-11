package com.rainc.tools.viewmodel

import android.os.Process
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.SaverScope
import androidx.compose.runtime.saveable.autoSaver
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rainc.tools.CommandQueue
import com.rainc.tools.Mutator
import com.rainc.tools.ScreenKey
import com.rainc.tools.UIErrorHandler
import com.rainc.tools.UIEvent
import com.rainc.tools.UIState
import com.rainc.tools.compose.UiMessage
import com.rainc.tools.extension.logger
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.asCoroutineDispatcher
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.job
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.util.concurrent.Executors
import kotlin.coroutines.EmptyCoroutineContext
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KClass
import kotlin.reflect.KProperty

abstract class BaseViewModel<State: UIState, Event : UIEvent, PresenterEvent>(
    initialState: State,
    saveState: Boolean = false,
    stateSaver: Saver<State, Any> = autoSaver(),
) : ScreenViewModel<State, Event, PresenterEvent>,
    ViewModel(),
    CoroutineScope {
    protected abstract val screenKey: ScreenKey

    protected open val errorConsumer: (Throwable) -> Unit = { error ->
        if (error is Exception) {
            launch {
                sendUiMessage(error.let { errorHandler.getUIMessage(it) })
            }
        }
    }

    protected val logger
        get() = logger()

    protected val emptyMutation: Mutator<State>
        get() = { state -> state }

    final override val stateFlow: StateFlow<State> by ::mutableStateFlow
    final override val presenterEventsFlow: Flow<PresenterEvent?> by ::eventsQueue
    final override val uiMessagesFlow: Flow<UiMessage?> by ::uiMessagesQueue

    final override val coroutineContext = viewModelScope.coroutineContext
        .plus(Executors.newSingleThreadExecutor {
            Thread(it, this::class.simpleName!!)
        }.also { service ->
            service.execute { Process.setThreadPriority(Process.THREAD_PRIORITY_FOREGROUND) }
        }.asCoroutineDispatcher().also {
            addCloseable(it)
        })
        .plus(CoroutineExceptionHandler { _, exception ->
            logger?.e(exception, "Unhandled error")
            errorConsumer(exception)
        })

    protected abstract val errorHandler: UIErrorHandler
    protected abstract val savedStateHandle: SavedStateHandle

    private val mutableStateFlow: MutableStateFlow<State> = MutableStateFlow(initialState).also { mutableStateFlow ->
        if (saveState) {
            val savedState = SavedState("state", stateSaver) { initialState }
            mutableStateFlow.value = savedState.value

            launch(Dispatchers.Main) {
                mutableStateFlow.collect { state ->
                    savedState.value = state
                }
            }
        }
    }
    private val eventsQueue: CommandQueue<PresenterEvent> = CommandQueue()
    private val uiMessagesQueue: CommandQueue<UiMessage> = CommandQueue()

    private val stateChangeMutex = Mutex()
    private val processingEventMap: MutableMap<KClass<out Event>, EventQueueEntry> by lazy(LazyThreadSafetyMode.NONE) { mutableMapOf() }

    init {
        logger?.debug { "init" }
    }

    protected abstract suspend fun handleEvent(event: Event)

    final override fun PresenterEvent.handled() {
        eventsQueue.handled(this)
        logger?.debug { "PresenterEvent.handled - $this" }
    }

    final override fun UiMessage.handled() {
        uiMessagesQueue.handled(this)
        logger?.debug { "UiMessage.handled - $this" }
    }

    final override fun postEvent(event: Event) {
        logger?.debug { "postEvent - $event" }

        val context = if (event.isAsync.not()) Dispatchers.Main.immediate else EmptyCoroutineContext
        when (event.policy) {
            UIEvent.Policy.CONCURRENT -> {
                launch(context) {
                    logger?.debug { "handleEvent - $event" }
                    handleEvent(event)
                    logger?.debug { "Event handled - $event" }
                }
            }
            UIEvent.Policy.SEQUENTIAL,
            UIEvent.Policy.ONLY_LAST,
            UIEvent.Policy.DROP_IF_PROCESSING -> {
                val queueEntry = processingEventMap.getOrPut(event::class) { EventQueueEntry(event) }

                launch(context) {
                    queueEntry.mutex.withLock {
                        when (event.policy) {
                            UIEvent.Policy.ONLY_LAST -> cancelEvent(event)
                            UIEvent.Policy.SEQUENTIAL -> queueEntry.currentProcessingJob?.also {
                                logger?.debug { "Event $event waiting previous ${queueEntry.currentProcessingEvent}" }
                            }?.join()
                            UIEvent.Policy.DROP_IF_PROCESSING -> if (queueEntry.currentProcessingJob?.isActive ?: false) {
                                logger?.debug { "Event dropped: $event" }
                                return@launch
                            }
                            UIEvent.Policy.CONCURRENT -> Unit // Already handled.
                        }

                        queueEntry.currentProcessingEvent = event
                        queueEntry.currentProcessingJob = coroutineContext.job
                    }

                    try {
                        logger?.debug { "handleEvent - $event" }
                        handleEvent(event)
                        logger?.debug { "Event handled - $event" }
                    } finally {
                        queueEntry.currentProcessingEvent = null
                        queueEntry.currentProcessingJob = null
                    }
                }
            }
        }
    }

    protected suspend fun cancelEvent(event: Event) {
        val entry = processingEventMap[event::class] ?: return
        val job = entry.currentProcessingJob ?: return
        if (job.isCancelled || job.isCompleted) return

        val event = entry.currentProcessingEvent
        job.cancelAndJoin().also { logger?.debug { "Event cancelled: $event" } }
    }

    protected suspend fun sendEvent(event: PresenterEvent) {
        eventsQueue.send(event)
    }

    protected fun sendError(exception: Throwable) {
        if (exception is CancellationException) throw exception

        logger?.e(exception, "sendError")
        errorConsumer.invoke(exception)
    }

    protected suspend fun sendUiMessage(uiMessage: UiMessage?) {
        if (uiMessage == null) {
            logger?.debug { "Clear UI message" }
            uiMessagesQueue.handled(null)
        } else {
            uiMessagesQueue.send(uiMessage)
            logger?.debug { "sendUIMessage - $uiMessage" }
        }
    }

    protected suspend fun updateState(vararg mutations: Mutator<State>) = stateChangeMutex.withLock {
        val newState = mutations.fold(state) { state, mutation ->
            mutation.invoke(state)
        }

        mutableStateFlow.emit(newState).also {
            logger?.debug { "updateState - $newState" }
        }
    }

    protected suspend inline fun updateStateInBatch(block: MutationBatchBuilder.() -> Unit) {
        val mutationsHolder = mutableListOf<Mutator<State>>()

        try {
            MutationBatchBuilder(mutationsHolder).block()
        } finally {
            updateState(mutations = mutationsHolder.toTypedArray())
        }
    }

    protected fun executeSavable(key: String, block: () -> Unit) {
        var isExecuted: Boolean by SavedState(key) { false }
        if (isExecuted.not()) {
            @Suppress("AssignedValueIsNeverRead")
            isExecuted = true
            block()
        }
    }

    /**
     * Class that holds all mutation that will be applied at once.
     */
    protected inner class MutationBatchBuilder(private val mutationHolder: MutableList<Mutator<State>>) {
        fun updateState(mutation: Mutator<State>) {
            mutationHolder.add(mutation)
        }

        fun updateState(vararg mutations: Mutator<State>) {
            mutationHolder.addAll(mutations)
        }

        suspend fun updateStateNow(mutation: Mutator<State>) =
            this@BaseViewModel.updateState(mutation)

        suspend fun updateStateNow(vararg mutations: Mutator<State>) {
            this@BaseViewModel.updateState(*mutations)
        }
    }

    override fun onCleared() {
        super.onCleared()

        for (key in savedStateHandle.keys()) {
            savedStateHandle.remove<Any>(key)
        }

        logger?.debug { "cleared" }
    }

    private inner class SavedState<T>(
        private val key: String,
        private val saver: Saver<T, Any> = autoSaver(),
        initialValue: () -> T
    ) : ReadWriteProperty<Any?, T> {
        var value: T = savedStateHandle.get<Any>(key)?.let { saver.restore(it) } ?: initialValue().also { value = it }
            set(value) {
                field = value
                savedStateHandle[key] = with(saver) {
                    SaverScope { true }.save(value)
                }
            }

        override operator fun getValue(thisRef: Any?, property: KProperty<*>): T = value
        override operator fun setValue(thisRef: Any?, property: KProperty<*>, value: T) {
            this.value = value
        }
    }

    private inner class EventQueueEntry(
        var currentProcessingEvent: Event?,
        var currentProcessingJob: Job? = null,
        val mutex: Mutex = Mutex(),
    )
}
