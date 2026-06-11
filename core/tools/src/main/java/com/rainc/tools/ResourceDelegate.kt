package com.rainc.tools

import android.graphics.drawable.Drawable
import androidx.annotation.ArrayRes
import androidx.annotation.ColorRes
import androidx.annotation.DimenRes
import androidx.annotation.DrawableRes
import androidx.annotation.IntegerRes
import androidx.annotation.PluralsRes
import androidx.annotation.StringRes

interface ResourceDelegate {
    fun getString(@StringRes resId: Int): String
    fun getString(@StringRes resId: Int, vararg formatArgs: Any?): String
    fun getStringList(@ArrayRes resId: Int): List<String>
    fun getQuantityString(@PluralsRes id: Int, quantity: Int, vararg formatArgs: Any): String
    fun getDrawable(@DrawableRes resId: Int): Drawable
    fun getDimension(@DimenRes resId: Int): Int
    fun getInteger(@IntegerRes resId: Int): Int
    fun getColor(@ColorRes resId: Int): Int
}