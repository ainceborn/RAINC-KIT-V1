package com.rainc.tools

import com.rainc.tools.compose.UiMessage

interface UIErrorHandler {
    fun getUIMessage(exception: Exception): UiMessage
}
