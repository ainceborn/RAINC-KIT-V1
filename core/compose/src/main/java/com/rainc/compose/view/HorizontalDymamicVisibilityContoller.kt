package com.rainc.compose.view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun HorizontalDynamicVisibilityController(
    modifier: Modifier = Modifier,
    isVisible:Boolean,
    hiddenContentAlignment: Alignment.Vertical,
    enterAnimation: EnterTransition = fadeIn() + expandHorizontally(),
    exitAnimation: ExitTransition = fadeOut() + shrinkHorizontally(),
    content: @Composable  RowScope.()->Unit,
    hiddenContent : @Composable AnimatedVisibilityScope.() ->Unit){

    Row(modifier) {

        content.invoke(this)
        AnimatedVisibility(
            visible = isVisible,
            modifier = Modifier.align(hiddenContentAlignment),
            enter = enterAnimation,
            exit = exitAnimation) {
            hiddenContent.invoke(this)
        }
    }

}