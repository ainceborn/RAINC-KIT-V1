package com.rainc.compose.view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.rainc.compose.view.animation.ArcRotationAnimation

@Composable
fun BoxScope.BoxProgressBar(
    size:Dp = 70.dp,
    visibilityState: MutableTransitionState<Boolean> = MutableTransitionState(true)
) {
    AnimatedVisibility(
        visibleState = visibilityState,
        modifier = Modifier.align(Alignment.Center),
        enter =fadeIn(),
        exit =  fadeOut(),
    ) {
        ArcRotationAnimation(viewSize = size)
    }
}