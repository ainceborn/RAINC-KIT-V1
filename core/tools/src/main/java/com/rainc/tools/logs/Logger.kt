package com.rainc.tools.logs

interface Logger {
    fun logException(tag: String, message: String,  exception: Throwable? = null)
    fun logInfo(tag: String, message: String, exception: Throwable? = null)
    fun logDebugInfo(tag: String, message: String, exception: Throwable? = null)
}