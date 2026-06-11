package com.rainc.compose.view.user.profile

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rainc.compose.tools.profilePreviewImageURL
import com.rainc.compose.view.ImageLoadingType
import com.rainc.compose.view.RounderImage

@Composable
fun UserDataView(
    name:String,
    email:String,
    profileURL:String = "",
    isAnonymous:Boolean,
    modifier: Modifier,
    onUserAvatarClick : (()->Unit)? = null
){
    Column(modifier) {
        val primaryColor = MaterialTheme.colorScheme.primary
        Spacer(modifier = Modifier.height(24.dp))
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Center){
            RounderImage(
                url = if(isAnonymous) profilePreviewImageURL else profileURL,
                imageSize = 80.dp,
                borderSize = 5.dp,
                loaderType = ImageLoadingType.Loader,
                borderColor = contentColorFor(backgroundColor = primaryColor),
                onClick = onUserAvatarClick
            )
        }
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = name,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = contentColorFor(backgroundColor = primaryColor)
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = email.ifBlank { "Email is not specified" },
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            color = contentColorFor(backgroundColor = primaryColor)
        )

        Spacer(modifier = Modifier.height(12.dp))
    }

}

@Preview(showBackground = true)
@Composable
fun UserDataViewPreview(){
    Column(Modifier.fillMaxWidth()) {
        UserDataView(
            name = "Kanstantsin Valeitsenak",
            email = "reus.ainceborn@gmail.com",
            isAnonymous = true,
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .align(CenterHorizontally))
    }
}