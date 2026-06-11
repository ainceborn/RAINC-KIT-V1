package com.rainc.compose.view

import android.widget.Toast
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animate
import androidx.compose.animation.core.repeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rainc.coroutinecore.extension.updateUI
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun RAINCEnterTextView(onEnterText:(String)->Unit){

    var text by remember { mutableStateOf("") }
    var clickable by remember { mutableStateOf(true) }
    val scope = rememberCoroutineScope()
    var rotation by remember {
        mutableStateOf(0f)
    }

    HorizontalDynamicVisibilityController(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 2.dp, top = 4.dp, end = 2.dp, bottom = 8.dp),
        isVisible = text.isNotEmpty(),
        hiddenContentAlignment = Alignment.CenterVertically,
        content = {

            val shapeColor = MaterialTheme.colorScheme.primary


            RAINCTextField(
                modifier = Modifier
                    .height(100.dp)
                    .weight(1f)
                    .padding(start = 16.dp, end = 16.dp)
                    .border(
                        width = 1.dp,
                        color = shapeColor.copy(alpha = if (text.isEmpty()) 0.4f else 1f),
                        shape = RoundedCornerShape(size = 16.dp)
                    ),
                placeHolderText = "Set ID",
                text = text,
                onValueChange = {
                    text = it
                },
                maxLines = 5
            )
        },
        hiddenContent = {
            IconButton(
                enabled = text.isNotEmpty(),
                onClick = {
                    if(clickable && text.isNotEmpty()){
                        scope.animateRotatedAction(onNewRotationValue = { rotation = it }){

                            updateUI {
                                onEnterText.invoke(text)
                            }
                            text = ""
                            clickable = true
                        }
                    }
                },
                modifier = Modifier
                    .alpha(if (text.isNotEmpty()) 1f else 0.3f)
                    .padding(end = 8.dp)
                    .rotate(rotation)
            ) {
                Icon(
                    imageVector = Icons.Default.AddCircle,
                    contentDescription = "Add Id to Participants List",
                    modifier = Modifier.size(32.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }
    )

}

private fun CoroutineScope.animateRotatedAction(
    onNewRotationValue:(Float)->Unit,
    block: suspend ()->Unit){
    launch(Dispatchers.Default) {
        launch(Dispatchers.Default) {
            delay(500.milliseconds)
            block.invoke()
        }
        animate(
            initialValue = 0f,
            targetValue = 450f,
            animationSpec = repeatable(
                iterations = 1,
                animation = tween(700, easing = CubicBezierEasing(0.3f, 0.75f, 0.9f, 1f)),
                repeatMode = RepeatMode.Restart
            ),
            block = { newValue, _ ->  onNewRotationValue.invoke(newValue)  }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EnterIdViewPreview(){
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        val context =  LocalContext.current
        RAINCEnterTextView(
            onEnterText = {
                Toast.makeText(context,it,Toast.LENGTH_SHORT).show()
            }
        )
    }
}