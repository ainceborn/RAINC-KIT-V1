package com.rainc.tools.extension

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.util.DisplayMetrics
import android.util.Log
import android.view.WindowManager
import android.widget.Toast

val Context.displayMetrics: DisplayMetrics
    get()
    {
        val windowManager = getSystemService(Context.WINDOW_SERVICE) as WindowManager
        val displayMetrics = DisplayMetrics()
        windowManager.defaultDisplay.getMetrics(displayMetrics)
        return displayMetrics
    }


fun Context.copyIdToClipboard(
    label:String,
    text:String,
    copiedTextMessage:String) {
    runCatching {
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
        val clip = ClipData.newPlainText(label, text)
        clipboard.setPrimaryClip(clip)
        Toast.makeText(this, copiedTextMessage, Toast.LENGTH_LONG).show()
    }.onFailure { Log.e("clipboard","copy error", it)}
}