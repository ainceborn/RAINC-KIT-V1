package com.rainc.generic.data.model

import androidx.compose.runtime.Immutable
import com.rainc.generic.data.model.user.GenerationQRCodeDataModel

@Immutable
data class UserProfileDataModel(
    val name:String,
    val email:String,
    val profileURL:String = "",
    val isAnonymous:Boolean,
    val encryptedId:String?,
    val qrCodeDataModel: GenerationQRCodeDataModel? = null
)