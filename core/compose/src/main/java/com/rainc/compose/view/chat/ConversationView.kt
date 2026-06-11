package com.rainc.compose.view.chat

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment.Companion.CenterVertically
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rainc.compose.view.ImageLoadingType
import com.rainc.compose.view.RounderImage
import com.rainc.generic.data.model.ConversationPreviewModel
import com.rainc.theme.RITheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.withContext
import java.util.Locale

@Composable
fun ConversationPreview(
    model: ConversationPreviewModel,
    onClick: (String) -> Unit
) {
    Box(modifier = Modifier
        .clickable {
            onClick.invoke(model.id)
        }) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, top = 8.dp, bottom = 8.dp, end = 8.dp)
        ) {
            RounderImage(
                url = model.conversationIconURL,
                loaderType = ImageLoadingType.Loader,
                borderSize = 1.dp,
                imageSize = 50.dp,
                borderColor = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.width(12.dp))

            Text(
                modifier = Modifier
                    .weight(1f)
                    .align(CenterVertically),
                text = model.conversationName,
                style = MaterialTheme.typography.titleMedium,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ConversationPreviewViewPreview() {
    RITheme {
        ConversationPreview(
            model = ConversationPreviewModel(
                id = "Id",
                conversationName = "Secret Chat",
                conversationIconURL = ""
            ), onClick = {}
        )
    }
}

fun capitalize(str: String): String {

    return str.split(" ").joinToString(" ") { phrase ->
        phrase.replaceFirstLatterChar {
            if (it.isLetter()) it.titlecase(Locale.getDefault()) else it.toString()
        }
    }
}

suspend fun capitalizeParallel(str: String): String = withContext(Dispatchers.Default) {
    str.split(" ").map { phrase ->
        async(Dispatchers.Default) {
            phrase.replaceFirstLatterChar {
                if (it.isLetter()) it.titlecase(Locale.getDefault()) else it.toString()
            }
        }
    }.awaitAll().joinToString { "" }
}

public inline fun String.replaceFirstLatterChar(transform: (Char) -> CharSequence): String {
    return if (isNotEmpty()) {
        val firstLatter = indexOfFirst { it.isLetter() }
        if (firstLatter == -1) return this

        substring(0, firstLatter) + transform(this[firstLatter]).toString() +
                if (firstLatter != lastIndex) substring(firstLatter + 1) else ""
    } else this
}


