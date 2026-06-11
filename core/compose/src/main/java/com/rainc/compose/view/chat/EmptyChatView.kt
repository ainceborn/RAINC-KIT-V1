package com.rainc.compose.view.chat

import androidx.compose.foundation.Image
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
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rainc.compose.R
import com.rainc.theme.RITheme

@Composable
fun BoxScope.EmptyChatView() {
    Column(
        Modifier
            .align(Alignment.Center)
            .padding(20.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(color = MaterialTheme.colorScheme.primary)
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = LocalContext.current.getString(R.string.no_message_here_yet),
            color = MaterialTheme.colorScheme.background,
            modifier = Modifier.fillMaxWidth(0.6f),
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier
            .height(8.dp)
            .fillMaxWidth(0.6f))
        Text(
            text = LocalContext.current.getString(R.string.let_is_sent_first_message),
            color = MaterialTheme.colorScheme.background,
            modifier = Modifier.fillMaxWidth(0.6f),
            textAlign = TextAlign.Center,
        )
        Image(
            painterResource(id = R.drawable.pinbvin),
            contentDescription = "Hi icon",
            modifier = Modifier
                .size(120.dp)
                .align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(4.dp))
    }
}


@Preview(showBackground = true)
@Composable
fun EmptyChatViewPreview(){
    RITheme {
        Box(modifier = Modifier.fillMaxSize()){
            EmptyChatView()
        }
    }
}