package com.rainc.compose.view.chat

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.rainc.generic.data.model.ConversationPreviewModel

@Composable
fun ConversationPreviewList(items:List<ConversationPreviewModel>, onItemClick:(String) -> Unit){
    LazyColumn(modifier = Modifier.fillMaxSize()){
        items(items = items){ model ->
            ConversationPreview(model = model, onClick = onItemClick)
        }
    }
}