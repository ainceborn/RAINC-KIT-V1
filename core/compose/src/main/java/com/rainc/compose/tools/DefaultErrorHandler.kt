package com.rainc.compose.tools

//noinspection UsingMaterialAndMaterial3Libraries
import androidx.compose.material.SnackbarDuration
import com.rainc.tools.UIErrorHandler
import com.rainc.tools.ErrorMessageProvider
import com.rainc.tools.compose.UiMessage

class DefaultErrorHandler(private val errorMessageProvider: ErrorMessageProvider): UIErrorHandler {
    override fun getUIMessage(exception: Exception): UiMessage {
        val message = errorMessageProvider.getErrorMessage(exception)
        return UiMessage.SnackBar(message, SnackbarDuration.Short)
    }
}