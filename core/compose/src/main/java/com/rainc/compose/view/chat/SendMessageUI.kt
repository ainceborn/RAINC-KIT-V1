package com.rainc.compose.view.chat

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.IconButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Text
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment.Companion.BottomCenter
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rainc.compose.view.HorizontalDynamicVisibilityController
import com.rainc.theme.RITheme

@Composable
fun SendMessageUI(onMessageSend: (String) ->Unit){
    var text by remember { mutableStateOf(TextFieldValue("")) }

    HorizontalDynamicVisibilityController(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 2.dp, top = 4.dp, end = 2.dp, bottom = 8.dp),
        isVisible = text.text.isNotEmpty(),
        hiddenContentAlignment = CenterVertically,
        content = {
            OutlinedTextField(
                value = text,
                onValueChange ={
                    text = it
                },
                placeholder = { Text(text = "Your Message") },
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 16.dp, end = 16.dp),
                shape = RoundedCornerShape(size = 24.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    textColor = MaterialTheme.colorScheme.onSurface,
                    cursorColor = MaterialTheme.colorScheme.primary,
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    placeholderColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            )
        },

        hiddenContent = {
            SendMessageButton(isMessageTextEmpty = text.text.isEmpty()) {
                onMessageSend.invoke(text.text)
                text = TextFieldValue()
            }
        }
    )
}

@Composable
private fun SendMessageButton(
    isMessageTextEmpty:Boolean,
    onClick: ()->Unit
){
    IconButton(
        enabled = isMessageTextEmpty.not(),
        onClick = onClick,
        modifier = Modifier
            .alpha(if (isMessageTextEmpty.not()) 1f else 0.3f)
            .padding(end = 8.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Send,
            contentDescription = "Send Message"
        )
    }
}

@Preview
@Composable
fun SendMessageUIPreview(){
    RITheme {
        Box(Modifier.fillMaxSize()) {
            Box(modifier = Modifier
                .align(BottomCenter)
                .padding(bottom = 4.dp)){
                SendMessageUI { message ->

                }
            }
        }
    }
}