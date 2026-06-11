package com.rainc.compose.view.chat

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.rainc.generic.data.model.ConversationType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessageActions(
    isVisible: Boolean,
    onConversationTypeSelected : (ConversationType) ->Unit,
    onDismissRequest: () -> Unit) {
    if (isVisible) {
        ModalBottomSheet(onDismissRequest = onDismissRequest, modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "New Conversation",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier
                    .padding(start = 8.dp)
                    .fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }
    }
}

enum class MessageAction{
    DELETE, EDIT;
}