package com.rainc.compose.view.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment.Companion.Center
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun BoxScope.MessagesIssueView(exception: Throwable){
    MessagesIssueView(errorMessage = exception.localizedMessage)
}

@Composable
fun BoxScope.MessagesIssueView(errorMessage: String){
    val backgroundColor = MaterialTheme.colorScheme.primary
    Box(
        Modifier
            .align(Center)
            .fillMaxWidth(0.65f)
            .clip(RoundedCornerShape(16.dp))
            .background(color = backgroundColor)){

        Column(
            Modifier
                .align(Center)
                .padding(20.dp)
                .fillMaxWidth()) {
            Spacer(modifier = Modifier.height(16.dp))

            Icon(
                imageVector = Icons.Default.ErrorOutline,
                contentDescription = "Error",
                tint = contentColorFor(backgroundColor),
                modifier = Modifier
                    .align(CenterHorizontally)
                    .size(45.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = errorMessage,
                color =  contentColorFor(backgroundColor),
                modifier = Modifier
                    .align(CenterHorizontally)
                    .fillMaxWidth(),
                style = MaterialTheme.typography.titleSmall,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MessagesIssueViewPreview(){
    Box(modifier = Modifier.fillMaxSize()){
        MessagesIssueView(exception = Throwable("Error"))
    }
}