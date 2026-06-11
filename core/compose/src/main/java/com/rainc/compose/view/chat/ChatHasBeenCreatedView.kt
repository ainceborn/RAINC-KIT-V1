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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rainc.compose.R
import com.rainc.theme.RITheme

@Composable
fun BoxScope.ChatHasBeenCreatedView() {
    Column(
        Modifier
            .align(Alignment.Center)
            .padding(20.dp)
            .fillMaxWidth(fraction = 0.7f)
            .clip(RoundedCornerShape(16.dp))
            .background(color = MaterialTheme.colorScheme.primary)
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = "✨✨✨",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier
            .height(8.dp)
            .fillMaxWidth(0.6f))
        Text(
            text = "Chat has been created",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleLarge,
        )
        Image(
            painterResource(id = R.drawable.ic_congratulation),
            contentDescription = "Hi icon",
            modifier = Modifier
                .size(140.dp)
                .align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(4.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun ChatHasBeenCreatedViewPreview(){
    RITheme {
        Box(Modifier.fillMaxSize()){
            ChatHasBeenCreatedView()

            Button(
                onClick = { /*TODO*/ },
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 40.dp),
                shape = RoundedCornerShape(size = 32.dp),
                colors = ButtonDefaults.buttonColors(
                    contentColor = contentColorFor(MaterialTheme.colorScheme.primary),
                    containerColor = MaterialTheme.colorScheme.primary
                )) {
               Text(
                    text = "Continue",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(all = 4.dp)
                )
            }
        }
    }
}