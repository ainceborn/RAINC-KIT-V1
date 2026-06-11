package com.rainc.tools.compose

import androidx.compose.material.SnackbarDuration
import androidx.compose.runtime.Immutable


@Immutable
sealed class UiMessage {
    data class SnackBar(
        val message: String,
        val duration: SnackbarDuration,
        val actionLabel: String? = null,
        val action: (() -> Unit)? = null,
        val dismissListener: (() -> Unit)? = null
    ) : UiMessage()

    class Toast(val message: String) : UiMessage()

    class SimpleDialog(
        val title: String? = null,
        val message: String,
        val additionalMessage: String? = null,
        val action: (() -> Unit)? = null,
        val dismissListener: (() -> Unit)? = null
    ) : UiMessage()

    class ConfirmationDialog(
        val title: String? = null,
        val message: String? = null,
        val additionalMessage: String? = null,
        val positiveButtonText: String,
        val positiveButtonCallback: (() -> Unit)? = null,
        val negativeButtonText: String,
        val negativeButtonCallback: (() -> Unit)? = null,
        val buttonsColor: ButtonsColor = ButtonsColor.regular(),
        val dismissListener: (() -> Unit)? = null
    ) : UiMessage()

    class ActionDialog(
        val title: String? = null,
        val message: String? = null,
        val additionalMessage: String? = null,
        val negativeButtonText: String? = null,
        val negativeButtonCallback: (() -> Unit)? = null,
        val actionButtons: List<ActionButton>,
        val buttonsColor: ButtonsColor = ButtonsColor.regular(),
        val dismissListener: (() -> Unit)? = null
    ) : UiMessage()

    data class ActionButton(
        val text: String,
        val callback: (() -> Unit)? = null,
        val color: ButtonsColor.ButtonColor? = null
    )

    data class ButtonsColor(val positiveButtonColor: ButtonColor, val negativeButtonColor: ButtonColor) {
        companion object {
            fun regular() = ButtonsColor(
                positiveButtonColor = ButtonColor.SUCCESS,
                negativeButtonColor = ButtonColor.ERROR
            )
        }

        enum class ButtonColor {
            SUCCESS, ERROR
        }
    }
}