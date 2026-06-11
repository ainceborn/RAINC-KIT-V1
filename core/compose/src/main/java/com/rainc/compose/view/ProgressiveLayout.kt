package com.rainc.compose.view

import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun ProgressiveLayout(
    modifier: Modifier,
    loaderVisibilityState: MutableTransitionState<Boolean> = MutableTransitionState(true),
    contentAlignment: Alignment = Alignment.TopStart,
    content: @Composable BoxScope.() ->Unit,
    loader: @Composable BoxScope.(MutableTransitionState<Boolean>) ->Unit = { visibilityState ->
        BoxProgressBar(visibilityState = visibilityState)
    }
){
    Box(modifier) {
        val blurValue by animateDpAsState(
            targetValue = if (
                loaderVisibilityState.currentState ||
                loaderVisibilityState.targetState
            ) {
                6.dp
            } else {
                0.dp
            },
            label = "blur"
        )

        Box(
            modifier = Modifier.fillMaxSize().blur(blurValue),
            contentAlignment = contentAlignment){

            content(this)
        }

        loader(loaderVisibilityState)
    }
}