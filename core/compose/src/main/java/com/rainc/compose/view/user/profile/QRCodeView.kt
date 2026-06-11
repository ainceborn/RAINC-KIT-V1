package com.rainc.compose.view.user.profile

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.unit.dp

@Composable
fun QRCodeView(idQR:Bitmap){
    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center){
        Image(
            bitmap =idQR.asImageBitmap() ,
            contentDescription = "ID QR CODE",
            modifier = Modifier.size(300.dp).align(Alignment.Center))
    }
}