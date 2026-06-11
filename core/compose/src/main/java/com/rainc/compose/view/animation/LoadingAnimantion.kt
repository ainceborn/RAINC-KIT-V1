package com.rainc.compose.view.animation


import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.rainc.theme.RITheme

@Preview
@Composable
fun PreviewArcRotationAnimation() {
    RITheme {
        ArcRotationAnimation(viewSize = 100.dp)
    }
}

@Composable
fun ArcRotationAnimation(
    viewSize:Dp = 100.dp,
    color: Color = MaterialTheme.colorScheme.secondary
) {
    val infiniteTransition = rememberInfiniteTransition()

    var deicerIndex = 1f

    if(viewSize<100.dp){
        deicerIndex = viewSize/120.dp
    }

    val layer1Angle1 by infiniteTransition.animateFloat(
        initialValue = 0F,
        targetValue = 180F,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    val layer1Angle2 by infiniteTransition.animateFloat(
        initialValue = 180F,
        targetValue = 360F,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    val layer2Angle1 by infiniteTransition.animateFloat(
        initialValue = 270f,
        targetValue = 90F,
        animationSpec = infiniteRepeatable(
            animation = tween(500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    val layer2Angle2 by infiniteTransition.animateFloat(
        initialValue =450F ,
        targetValue = 270F,
        animationSpec = infiniteRepeatable(
            animation = tween(500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    val layer3Angle1 by infiniteTransition.animateFloat(
        initialValue = 0F,
        targetValue = 180F,
        animationSpec = infiniteRepeatable(
            animation = tween(350, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    val layer3Angle2 by infiniteTransition.animateFloat(
        initialValue = 180F,
        targetValue = 360F,
        animationSpec = infiniteRepeatable(
            animation = tween(350, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .padding(8.dp)
                .size(viewSize)
        ) {
            drawArc(
                color = color,
                startAngle = layer1Angle1,
                sweepAngle = 90f,
                useCenter = false,
                style = Stroke(width = 10f*deicerIndex, cap = StrokeCap.Round),
            )

            drawArc(
                color = color,
                startAngle = layer1Angle2,
                sweepAngle = 90f,
                useCenter = false,
                style = Stroke(width = 10f*deicerIndex, cap = StrokeCap.Round),
            )

            drawArc(
                color = color,
                startAngle = layer2Angle2,
                sweepAngle = 90f,
                useCenter = false,
                style = Stroke(width = 10f*deicerIndex, cap = StrokeCap.Round),
                size = size/2f,
                topLeft = center/2f
            )

            drawArc(
                color = color,
                startAngle = layer2Angle1,
                sweepAngle = 90f,
                useCenter = false,
                style = Stroke(width = 10f*deicerIndex, cap = StrokeCap.Round),
                size = size/2f,
                topLeft = center/2f
            )


            drawArc(
                color = color,
                startAngle = layer3Angle1,
                sweepAngle = 90f,
                useCenter = false,
                style = Stroke(width = 7f*deicerIndex, cap = StrokeCap.Round),
                size = size/4.5f,
                topLeft = center/1.31f
            )

            drawArc(
                color = color,
                startAngle = layer3Angle2,
                sweepAngle = 90f,
                useCenter = false,
                style = Stroke(width = 7f*deicerIndex, cap = StrokeCap.Round),
                size = size/4.5f,
                topLeft = center/1.31f
            )

        }
    }
}