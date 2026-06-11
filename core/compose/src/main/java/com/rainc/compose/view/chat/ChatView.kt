package com.rainc.compose.view.chat

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rainc.compose.view.BoxProgressBar
import com.rainc.coroutinecore.tools.LoadingState
import com.rainc.generic.data.model.MessageAuthor
import com.rainc.generic.data.model.MessageSource
import com.rainc.generic.data.model.MessageViewModel
import com.rainc.theme.RITheme
import com.rainc.utm.tool.isLoaded
import com.rainc.utm.tool.isLoading
import java.time.LocalDateTime

@Composable
fun ChatView(
    messagesState: LoadingState<List<MessageViewModel>>,
    onMessageSend: (String) -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        val listState: LazyListState = rememberLazyListState()

        var messagesList by remember {
            mutableStateOf<List<MessageViewModel>>(emptyList())
        }

        when (messagesState) {
            is LoadingState.NotInit -> {
                Box(
                    Modifier
                        .weight(1f)
                        .fillMaxWidth()) {
                    EmptyChatView()
                }
            }

            is LoadingState.Error -> {
                Box(Modifier.weight(1f).fillMaxWidth()) {
                    MessagesIssueView(exception = messagesState.error)
                }
            }

            else -> {


                Box(Modifier.weight(1f)) {

                    if (messagesState.isLoading()) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            BoxProgressBar()
                        }
                    }
                    if (messagesState.isLoaded()) {
                        messagesList = (messagesState as LoadingState.OnSuccessful).result
                    }

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .width(1.dp),
                        contentPadding = PaddingValues(vertical = 4.dp, horizontal = 2.dp),
                        state = listState,
                        reverseLayout = true
                    ) {
                        items(messagesList) { message ->
                            MessageView(model = message)
                        }
                        item { Spacer(modifier = Modifier.height(20.dp)) }
                    }
                }
            }
        }

        SendMessageUI(onMessageSend = onMessageSend)
    }
}

enum class ChatLoadingState() {
    NOT_INIT, LOADING, LOADED
}

@Preview(showBackground = true)
@Composable
fun ChatViewPreview() {
    val messagesList = remember {
        mutableStateListOf<MessageViewModel>()
    }

    messagesList.addAll(
        buildList {
            add(
                MessageViewModel(
                    id = "1",
                    text = "Hi!",
                    author = MessageAuthor.CURRENT_USER,
                    formattedDate = "19:10",
                    timestamp = 0,
                    source = MessageSource.SERVER
                )
            )
            add(
                MessageViewModel(
                    id = "2",
                    text = "Hello",
                    author = MessageAuthor.ANOTHER_USER,
                    formattedDate = "19:11",
                    timestamp = 0,
                    source = MessageSource.SERVER
                )
            )
            add(
                MessageViewModel(
                    id = "2",
                    text = "MessageView MessageView MessageView MessageView MessageView MessageView MessageView",
                    author = MessageAuthor.ANOTHER_USER,
                    formattedDate = "19:12",
                    timestamp = 0,
                    source = MessageSource.SERVER
                )
            )
        }.reversed()
    )

    RITheme {
        // A surface container using the 'background' color from the theme
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            ChatView(
                messagesState = LoadingState.OnSuccessful(messagesList.toList()),
                onMessageSend = {
                    val currentTime = LocalDateTime.now()
                    messagesList.add(
                        0,
                        MessageViewModel(
                            id = "${it.hashCode() + System.nanoTime()}",
                            text = it,
                            author = MessageAuthor.CURRENT_USER,
                            formattedDate = "${currentTime.hour}:${currentTime.minute}",
                            timestamp = 0,
                            source = MessageSource.SERVER
                        )
                    )
                })
        }
    }
}