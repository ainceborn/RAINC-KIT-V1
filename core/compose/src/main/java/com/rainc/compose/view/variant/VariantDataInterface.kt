package com.rainc.compose.view.variant

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector

interface VariantDataInterface {

    fun getVariantIcon(): ImageVector

    @StringRes
    fun getVariantName():Int

    @StringRes
    fun getVariantDescription():Int
}