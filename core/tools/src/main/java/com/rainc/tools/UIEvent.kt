package com.rainc.tools

interface UIEvent {
    val isAsync: Boolean
        get() = true

    val policy: Policy
        get() = Policy.CONCURRENT

    enum class Policy {
        CONCURRENT, SEQUENTIAL, ONLY_LAST, DROP_IF_PROCESSING
    }
}
