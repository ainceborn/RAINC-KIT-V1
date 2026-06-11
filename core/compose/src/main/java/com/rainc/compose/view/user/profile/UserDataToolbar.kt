package com.rainc.compose.view.user.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun UserDataToolbar(
    name:String,
    email:String,
    profileURL:String = "",
    isAnonymous:Boolean,
    onUserAvatarClick : (()->Unit)? = null
){

    Box(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomEnd = 16.dp, bottomStart = 16.dp))
            .background(color = MaterialTheme.colorScheme.primary)) {
        UserDataView(
            name = name,
            email =email ,
            isAnonymous = isAnonymous,
            profileURL = profileURL,
            onUserAvatarClick = onUserAvatarClick,
            modifier = Modifier
                .fillMaxWidth(0.85f)
                .align(Alignment.Center))
    }
}

@Preview(showBackground = true)
@Composable
fun UserDataToolbarPreview(){
    Column(Modifier.fillMaxWidth()) {
        UserDataToolbar(
            name = "Kanstantsin Valeitsenak",
            email = "reus.ainceborn@gmail.com",
            isAnonymous = true
        )
    }
}