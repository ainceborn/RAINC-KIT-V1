package com.rainc.compose.view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign

@Composable
fun RAINCTextField(
    text:String,
    modifier: Modifier,
    placeHolderText:String,
    maxLines:Int,
    onValueChange: (String) -> Unit){


    Box(modifier = modifier,
    ) {

        BasicTextField(
            value = text,
            modifier = Modifier.align(Alignment.Center),
            textStyle = MaterialTheme.typography.titleMedium.copy(
                textAlign = TextAlign.Center
            ),
            onValueChange = onValueChange,
            maxLines = maxLines
        )

        AnimatedVisibility(
            visible = text.isEmpty(),
            modifier =  Modifier.align(Alignment.Center),
            enter =fadeIn(),
            exit = fadeOut()) {
            Text(
                text = placeHolderText,
                modifier = Modifier.align(Alignment.Center),
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}