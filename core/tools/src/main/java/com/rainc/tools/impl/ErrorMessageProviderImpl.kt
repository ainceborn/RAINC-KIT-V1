package com.rainc.tools.impl

import com.rainc.tools.ErrorMessageProvider
import com.rainc.tools.ResourceDelegate

internal class ErrorMessageProviderImpl(private val resourceDelegate: ResourceDelegate):
    ErrorMessageProvider {
    override fun getErrorMessage(exception: Exception): String {
        return exception.message!!
    }
}