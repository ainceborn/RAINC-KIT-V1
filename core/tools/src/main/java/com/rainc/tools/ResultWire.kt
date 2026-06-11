package com.rainc.tools

object ResultWire {
    private val listeners = mutableMapOf<Any, ResultHolder>()

    fun setResultListener(key: Any, listener: (Any?) -> Unit) {
        listeners.getOrPut(key) { ResultHolder() }.listener = listener
    }

    fun sendResult(key: Any, data: Any?) {
        listeners.getOrPut(key) { ResultHolder() }.result = ResultHolder.Result(data)
    }

    fun remove(key: Any) {
        listeners.remove(key)
    }

    private class ResultHolder {
        var result: Result? = null
            set(value) {
                field = value

                listener?.invoke(value?.any)
            }

        var listener: ((Any?) -> Unit)? = null
            set(value) {
                field = value

                if (result != null) {
                    value?.invoke(result!!.any)
                }
            }

        @JvmInline
        value class Result(val any: Any?)
    }
}