package com.rainc.tools.impl

import android.content.Context
import androidx.annotation.ArrayRes
import androidx.annotation.DimenRes
import androidx.annotation.DrawableRes
import androidx.annotation.IntegerRes
import androidx.annotation.StringRes
import androidx.core.content.ContextCompat
import com.rainc.tools.ResourceDelegate

internal class ContextResourceDelegate(
    private val context: Context
) : ResourceDelegate {

    override fun getString(@StringRes resId: Int) = context.getString(resId)

    override fun getString(resId: Int, vararg formatArgs: Any?): String = context.getString(resId, *formatArgs)

    override fun getStringList(@ArrayRes resId: Int): List<String> = context.resources.getStringArray(resId).toList()

    override fun getQuantityString(id: Int, quantity: Int, vararg formatArgs: Any): String =
        context.resources.getQuantityString(id, quantity, *formatArgs)

    override fun getDrawable(@DrawableRes resId: Int) = ContextCompat.getDrawable(context, resId)!!

    override fun getDimension(@DimenRes resId: Int) = context.resources.getDimensionPixelSize(resId)

    override fun getInteger(@IntegerRes resId: Int) = context.resources.getInteger(resId)

    override fun getColor(resId: Int) = context.getColor(resId)
}