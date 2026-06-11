package com.rainc.tools.logs

import androidx.annotation.VisibleForTesting

object GlobalLogger: Logger {

    private const val KEY_DEFAULT_LOGGER = "DEFAULT_LOGGER"

    private val defaultLogger = DefaultLogger
    private val targetLoggers= mutableMapOf<String, Logger>()
    private val defaultLoggers = mutableMapOf<String, Logger>()

    init {
        defaultLoggers[KEY_DEFAULT_LOGGER] = defaultLogger
    }

    fun attachTargetLogger(targetLoggerId:String, logger: Logger) { targetLoggers[targetLoggerId] = logger }
    fun attachDefaultLogger(id:String, logger: Logger) { defaultLoggers[id] = logger }

    fun logTargetException(targetLoggerId:String?, tag: String, message: String,  exception: Throwable?) {
        runCatching {
            if (targetLoggerId == null) return@runCatching
            targetLoggers[targetLoggerId]?.logException(tag, message, exception)
        }
        logException(tag, message, exception)
    }

    fun logTargetInfo(targetLoggerId:String?, tag: String, message: String, exception: Throwable?) {
        runCatching {
            if (targetLoggerId == null) return@runCatching
            targetLoggers[targetLoggerId]?.logInfo(tag, message, exception)
        }
        logInfo(tag, message, exception)
    }

    fun logTargetDebugInfo(targetLoggerId:String?, tag: String, exception: Throwable?, message: String) {
        runCatching {
            if (targetLoggerId == null) return@runCatching
            targetLoggers[targetLoggerId]?.logDebugInfo(tag, message, exception)
        }
        logDebugInfo(tag, message, exception)
    }

    override fun logException(tag: String, message: String,  exception: Throwable?) {
        defaultLoggers.values.forEach {
            runCatching {
                it.logException(tag, message, exception)
            }
        }
    }

    override fun logInfo(tag: String, message: String,  exception: Throwable?) {
        defaultLoggers.values.forEach {
            runCatching {
                it.logInfo(tag, message, exception)
            }
        }
    }

    override fun logDebugInfo(tag: String, message: String,  exception: Throwable?) {
        defaultLoggers.values.forEach {
            runCatching {
                it.logDebugInfo(tag, message, exception)
            }
        }
    }

    fun detachTargetLogger(targetLoggerId:String): Unit {
        targetLoggers.remove(targetLoggerId)
    }
    fun detachDefaultLogger(id:String): Unit{
        defaultLoggers.remove(id)
    }

    @VisibleForTesting(otherwise = VisibleForTesting.NONE)
    fun getDefaultLogger(loggerId: String): Logger? {
        return defaultLoggers[loggerId]
    }

    @VisibleForTesting(otherwise = VisibleForTesting.NONE)
    fun getTargetLogger(loggerId: String): Logger? {
        return targetLoggers[loggerId]
    }
}