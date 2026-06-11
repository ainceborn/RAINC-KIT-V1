package com.rainc.generic.data.model.user

import androidx.compose.runtime.Immutable

@Immutable
data class GenerationQRCodeDataModel(
    val content:String,
    val qrParams: QRCodeDataModel
)