package com.rainc.tools

interface ErrorMessageProvider {
    fun getErrorMessage(exception: Exception): String
}