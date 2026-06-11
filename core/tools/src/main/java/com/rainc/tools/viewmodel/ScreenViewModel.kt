package com.rainc.tools.viewmodel

import com.rainc.tools.UIState
import com.rainc.tools.compose.UiMessage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

/**
 * Interface for all presenters in the app.
 */
interface ScreenViewModel<State : UIState, Event, PresenterEvent> {
    val stateFlow: StateFlow<State>
    val uiMessagesFlow: Flow<UiMessage?>
    val presenterEventsFlow: Flow<PresenterEvent?>

    val state: State
        get() = stateFlow.value

    fun postEvent(event: Event)

    /**
     * Mark current event as handled
     */
    fun UiMessage.handled()

    /**
     * Mark event as handled
     */
    fun PresenterEvent.handled()
}
