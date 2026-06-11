package com.rainc.kit.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.rainc.compose.view.ProgressiveLayout

class PreviewActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ProgressiveLayout(
                modifier = Modifier.fillMaxWidth(),
                content = {
                    Text("Hello World", modifier = Modifier.fillMaxWidth().align(Alignment.Center))
                }
            )
        }
    }
}