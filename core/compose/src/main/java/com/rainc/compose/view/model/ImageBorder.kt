package com.rainc.compose.view.model

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp

@Immutable
data class ImageBorder(
   val borderColor: Color = Color.Gray,
   val borderSize:Dp,
   val shape:Shape
)