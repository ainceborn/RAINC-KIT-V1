package com.rainc.compose.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rainc.compose.R
import com.rainc.theme.RITheme
import java.util.UUID

@Composable
fun IDView(id: String, onCopyID: (String) -> Unit) {
    AttributeView(name = LocalContext.current.getString(R.string.user_id)) {
        val containerColor = MaterialTheme.colorScheme.primary
        Column {
            Text(text = id, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(4.dp))
            Column(Modifier.fillMaxWidth()) {
                FloatingActionButton(
                    containerColor = containerColor,
                    onClick = { onCopyID.invoke(id) },
                    contentColor = contentColorFor(containerColor),
                    modifier = Modifier
                        .align(Alignment.End)
                        .padding(end = 4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ContentCopy,
                        contentDescription = "Copy ID Button"
                    )
                }
            }
            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun IDViewPreview() {
    RITheme {
        Column(Modifier.fillMaxSize()) {
            IDView(
                id = StringBuilder(UUID.randomUUID().toString())
                    .append(UUID.randomUUID().toString())
                    .append(UUID.randomUUID().toString())
                    .toString(),
                onCopyID = {}
            )
        }
    }
}