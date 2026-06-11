package com.rainc.tools

typealias Mutator<T> = (T) -> T
@JvmInline
value class ScreenKey(val value: String)