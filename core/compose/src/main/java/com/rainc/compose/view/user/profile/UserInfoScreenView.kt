package com.rainc.compose.view.user.profile

import android.graphics.Bitmap
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rainc.compose.view.IDView
import com.rainc.generic.data.model.UserProfileDataModel
import com.rainc.generic.data.model.user.GenerationQRCodeDataModel
import net.glxn.qrgen.android.QRCode

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun UserInfoScreenView(
    user: UserProfileDataModel,
    onUserAvatarClick: (() ->Unit)? = null,
    onCopyID:(String)->Unit){
    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(all = 8.dp),){
        stickyHeader {
            UserDataToolbar(
                name = user.name,
                email = user.email,
                isAnonymous = user.isAnonymous,
                onUserAvatarClick = onUserAvatarClick)
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }

        user.encryptedId?.let {
            item { IDView(id = it, onCopyID = onCopyID) }
            item { Spacer(modifier = Modifier.height(8.dp)) }
        }

        user.qrCodeDataModel?.let {
            generateQRCode(it) ?.let { qrCodeBitmap ->
                item {
                    QRCodeView(idQR = qrCodeBitmap)
                }
            }
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

private fun generateQRCode(qrCodeDataModel: GenerationQRCodeDataModel): Bitmap? {
    val model = qrCodeDataModel.qrParams
     return QRCode.from(qrCodeDataModel.content)
        .withSize(model.size,model.size)
        .withColor(model.onColor,model.offsetColor)
        .bitmap()
}