package com.rainc.compose.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun BoxScope.StepNavigationButton(text:String, onClick:()->Unit){
    Button(
        onClick = onClick,
        modifier = Modifier
            .align(Alignment.BottomCenter)
            .padding(bottom = 40.dp),
        shape = RoundedCornerShape(size = 32.dp),
        colors = ButtonDefaults.buttonColors(
            contentColor = contentColorFor(MaterialTheme.colorScheme.primary),
            containerColor = MaterialTheme.colorScheme.primary
        )) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(all = 4.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun StepNavigationButtonPreview() {
    Box(Modifier.fillMaxSize()){
        StepNavigationButton(
            text = "Next",
            onClick = {

            }
        )
    }
}