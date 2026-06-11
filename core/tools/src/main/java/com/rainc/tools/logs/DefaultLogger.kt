package com.rainc.tools.logs

import android.util.Log

internal object DefaultLogger: Logger {

    override fun logException(tag: String, message: String,  exception: Throwable?) {
        Log.e(tag, message, exception)
    }

    override fun logInfo(tag: String, message: String,  exception: Throwable?) {
        Log.i(tag, message, exception)
    }

    override fun logDebugInfo(tag: String, message: String,  exception: Throwable?) {
       Log.d(tag, message, exception)
    }
}