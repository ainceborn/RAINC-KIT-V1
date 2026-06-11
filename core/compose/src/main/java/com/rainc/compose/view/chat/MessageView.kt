package com.rainc.compose.view.chat

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.MoreTime
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rainc.generic.data.model.MessageAuthor
import com.rainc.generic.data.model.MessageSource
import com.rainc.generic.data.model.MessageViewModel

private val rounderDegreeValue = 16.dp

private val anotherUserMessageShape = RoundedCornerShape(
    bottomEnd = rounderDegreeValue,
    topEnd = rounderDegreeValue,
    topStart = rounderDegreeValue,
    bottomStart = 0.dp
)

private val currentUserMessageShape = RoundedCornerShape(
    bottomEnd = 0.dp,
    topEnd = rounderDegreeValue,
    topStart = rounderDegreeValue,
    bottomStart = rounderDegreeValue
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MessageView(
    model: MessageViewModel,
    theme: MessengerTheme = MessengerTheme(
        currentUserMessageBackgroundColor = MessageTheme(
            textColor = contentColorFor(MaterialTheme.colorScheme.primary),
            backgroundColor = MaterialTheme.colorScheme.primary
        ),
        anotherUsersMessageBackgroundColor = MessageTheme(
            textColor = contentColorFor(Color(0x2FF6E4FF)),
            backgroundColor =  Color(0x2FF6E4FF)
        )
    )
) {
    val messageAlignment = model.author.messageAlignment()
    val messageTheme = model.author.messageTheme(theme = theme)
    Box(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth(fraction = 0.9f)
                .align(messageAlignment)
        ) {
            Card(
                onClick = { /*TODO*/ },
                shape = model.author.messageShape(),
                modifier = Modifier
                    .padding(
                        top = 4.dp,
                        start = 4.dp,
                        end = 4.dp,
                        bottom = 2.dp
                    )
                    .wrapContentWidth()
                    .align(messageAlignment),
                colors = CardDefaults.cardColors(containerColor = messageTheme.backgroundColor)
            ) {
                Column(
                    modifier = Modifier.padding(
                        top = 4.dp,
                        start = 8.dp,
                        end = 8.dp,
                        bottom = 2.dp
                    )
                ) {
                    Text(
                        text = model.text,
                        modifier = Modifier.wrapContentWidth(),
                        style = MaterialTheme.typography.bodyLarge.copy(color = messageTheme.textColor)
                    )

                    Row(modifier = Modifier
                        .align(Alignment.End)) {

                        Text(
                            text = model.formattedDate,
                            modifier = Modifier
                                .wrapContentWidth()
                                .align(CenterVertically)
                                .padding(all = 4.dp),
                            style = MaterialTheme.typography.bodySmall.copy(color = messageTheme.textColor),
                            textAlign = TextAlign.End,
                        )
                        if(model.author == MessageAuthor.CURRENT_USER){
                            StatusIcon(
                                backgroundColor = messageTheme.textColor,
                                source = model.source
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RowScope.StatusIcon(backgroundColor:Color, source: MessageSource){
    val color = contentColorFor(backgroundColor = backgroundColor)
    Icon(
        imageVector =  when(source){
            MessageSource.SERVER -> Icons.Default.Done
            MessageSource.CACHE -> Icons.Default.MoreTime
        },
        contentDescription = "Message Status Icon",
        modifier = Modifier
            .size(16.dp)
            .align(CenterVertically),
        tint = color
    )
}

private fun MessageAuthor.messageTheme(theme: MessengerTheme): MessageTheme {
    return when (this) {
        MessageAuthor.CURRENT_USER -> theme.currentUserMessageBackgroundColor
        MessageAuthor.ANOTHER_USER -> theme.anotherUsersMessageBackgroundColor
    }
}

private fun MessageAuthor.messageShape(): Shape {
    return when (this) {
        MessageAuthor.CURRENT_USER -> currentUserMessageShape
        MessageAuthor.ANOTHER_USER -> anotherUserMessageShape
    }
}

private fun MessageAuthor.messageAlignment(): Alignment {
    return when (this) {
        MessageAuthor.CURRENT_USER -> Alignment.CenterEnd
        MessageAuthor.ANOTHER_USER -> Alignment.CenterStart
    }
}

data class MessengerTheme(
    val currentUserMessageBackgroundColor: MessageTheme,
    val anotherUsersMessageBackgroundColor: MessageTheme,
)

data class MessageTheme(
    val textColor:Color,
    val backgroundColor: Color
)
@Preview(showBackground = true)
@Composable
fun MessageViewPreview() {

    Column(Modifier.fillMaxWidth()) {
        MessageView(
            model = MessageViewModel(
                id = "1",
                text = "Hi!",
                author = MessageAuthor.CURRENT_USER,
                formattedDate = "19:10",
                timestamp = 0,
                source = MessageSource.SERVER
            )
        )

        Spacer(modifier = Modifier.height(4.dp))

        MessageView(
            model = MessageViewModel(
                id = "2",
                text = "Hello",
                author = MessageAuthor.ANOTHER_USER,
                formattedDate = "19:10",
                timestamp = 0,
                source = MessageSource.SERVER
            )
        )

        MessageView(
            model = MessageViewModel(
                id = "2",
                text = "MessageView MessageView MessageView MessageView MessageView MessageView MessageView",
                author = MessageAuthor.ANOTHER_USER,
                formattedDate = "19:10",
                timestamp = 0,
                source = MessageSource.SERVER
            )
        )

        MessageView(
            model = MessageViewModel(
                id = "2",
                text = "MessageView MessageView MessageView MessageView MessageView MessageView MessageView",
                author = MessageAuthor.CURRENT_USER,
                formattedDate = "19:10",
                timestamp = 0,
                source = MessageSource.CACHE
            )
        )
    }
}