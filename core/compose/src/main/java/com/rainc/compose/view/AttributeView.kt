package com.rainc.compose.view

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rainc.theme.RITheme

@Composable
fun AttributeView(
    name:String = "",
    isTitleEnable:Boolean = true,
    content: @Composable BoxScope.()->Unit){

    val textColor = MaterialTheme.colorScheme.onSurface

    Column(Modifier.fillMaxWidth()) {
        if(isTitleEnable){
            Text(
                text = name,
                style = MaterialTheme.typography.titleMedium,
                color = textColor,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(4.dp))
        }
        Card(
            shape = RoundedCornerShape(size = 12.dp),
            border = BorderStroke(width = 1.dp, color = textColor.copy(alpha = 0.4f)),
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.background)
        ) {
            Box(
                Modifier
                    .padding(all = 8.dp)
                    .fillMaxWidth()) {
                content.invoke(this)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AttributeViewPreview() {
    RITheme {
        Column(Modifier.fillMaxSize()) {
            AttributeView(
                name ="TEST ATTR",
                isTitleEnable = true,
                content = {
                    Spacer(modifier = Modifier
                        .size(40.dp)
                        .align(Alignment.Center)
                        .background(Color.Cyan)
                    )
                }
            )
            AttributeView(
                name ="ATTR",
                isTitleEnable = true,
                content = {
                    Spacer(modifier = Modifier
                        .size(40.dp)
                        .align(Alignment.Center)
                        .background(Color.Red)
                    )
                }
            )
        }
    }
}