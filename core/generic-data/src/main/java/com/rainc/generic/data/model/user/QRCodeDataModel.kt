package com.rainc.generic.data.model.user;

import androidx.compose.runtime.Immutable

@Immutable
data class QRCodeDataModel(
    val size:Int,
    val offsetColor:Int,
    val onColor:Int
)