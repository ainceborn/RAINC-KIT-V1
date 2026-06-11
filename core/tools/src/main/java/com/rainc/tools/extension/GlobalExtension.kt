package com.rainc.tools.extension

fun Any.logger(): com.rainc.tools.logs.ClassLogger {
    return com.rainc.tools.logs.ClassLogger(this::class.java.simpleName)
}