package com.rainc.tools.logs

class ClassLogger(private val className: String): Logger {

    fun debug(exception: Throwable? = null, message: ()-> String) {
        logDebugInfo(className, message(), exception)
    }

    fun e(t: Throwable?, message: String?, vararg args: Any?){
        val msg = if (message.isNullOrEmpty()) {
            "Exception occurred."
        } else {
            if (args.isNotEmpty()) {
                String.format(message, *args)
            } else {
                message
            }
        }
        logException(className, msg, t)
    }

    override fun logException(
        tag: String,
        message: String,
        exception: Throwable?
    ) {
        DefaultLogger.logException(tag, message, exception)
    }

    override fun logInfo(tag: String, message: String, exception: Throwable?) {
        DefaultLogger.logInfo(tag, message, exception)
    }

    override fun logDebugInfo(
        tag: String,
        message: String,
        exception: Throwable?
    ) {
        DefaultLogger.logDebugInfo(tag, message, exception)
    }
}