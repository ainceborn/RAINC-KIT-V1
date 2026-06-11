package com.rainc.compose.view

import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.animateDp
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.compose.AsyncImagePainter.State
import coil.request.ImageRequest
import com.rainc.compose.tools.testImageURL
import com.rainc.compose.view.model.ImageBorder
import com.rainc.theme.RITheme
import kotlinx.coroutines.Dispatchers
import kotlin.time.Duration.Companion.seconds
import kotlin.time.DurationUnit

@Composable
fun URLImageView(
    url:String,
    imageSize:Dp,
    border: ImageBorder? = null,
    loaderType: ImageLoadingType,
    onClick: (()-> Unit)? = null){

    when(loaderType){
        ImageLoadingType.Loader -> ImageWithLoader(
            url =url,
            imageSize = imageSize,
            border = border,
            onClick = onClick
        )
        ImageLoadingType.Resize -> ImageWithResizeAnimation(
            url =url,
            imageSize = imageSize,
            border = border,
            onClick = onClick
        )
        ImageLoadingType.NoLoader -> AsyncURLImage(
            url =url,
            imageSize = imageSize,
            border = border,
            onClick = onClick
        )
    }
}

@Composable
private fun ImageWithLoader(
    url:String,
    imageSize:Dp,
    border: ImageBorder? = null,
    onClick: (()-> Unit)? = null
){

    var imageLoadingState:State by remember { mutableStateOf(State.Empty) }

    val loadingState = remember {
        MutableTransitionState(true).apply { targetState =false}
    }

    loadingState.targetState = when(imageLoadingState){
        is State.Empty -> true
        is State.Error -> false
        is State.Loading -> true
        is State.Success -> false
    }

    updateTransition(
        transitionState = loadingState,
        label = "update state to ${loadingState.targetState}")

    Box(Modifier.size(imageSize)) {

        AsyncURLImage(
            url =url,
            imageSize = imageSize,
            onStateChange = { imageLoadingState = it },
            border = border,
            onClick = onClick)

        BoxProgressBar(visibilityState = loadingState, size = imageSize-2.dp)
    }

}

@Composable
private fun ImageWithResizeAnimation(
    url:String,
    imageSize:Dp,
    border: ImageBorder? = null,
    onClick: (()-> Unit)? = null
){

    var isLoaded by remember { mutableStateOf(false) }
    val resizeTransaction = updateTransition(targetState = isLoaded)

    val imageDynamicSize by resizeTransaction.animateDp(targetValueByState ={ isLoaded->
        if(isLoaded) imageSize else 0.dp
    }, label = "imageDynamicSize")

    val borderDynamicSize by resizeTransaction.animateDp(targetValueByState ={ isLoaded->
        if(isLoaded) border?.borderSize ?: 0.dp else 0.dp
    }, label = "imageDynamicSize")

    AsyncURLImage(
        url =url,
        imageSize = imageSize,
        containerSize = imageDynamicSize,
        border = border,
        borderSize = borderDynamicSize,
        onClick = onClick,
        onStateChange = { state ->
            isLoaded = state is State.Success
        })
}

@Composable
private fun AsyncURLImage(
    url:String,
    imageSize:Dp,
    containerSize:Dp = imageSize,
    border: ImageBorder? = null,
    borderSize:Dp = border?.borderSize?: 0.dp,
    onStateChange: (State) ->Unit = {},
    onClick: (()-> Unit)? = null
){

    var imageModifier:Modifier = Modifier
    imageModifier = imageModifier.size(containerSize)
    border?.let {
        imageModifier = imageModifier
            .clip(it.shape)
            .border(borderSize, border.borderColor, border.shape) }
    onClick?.let {
      imageModifier = imageModifier.clickable {  it.invoke() }
    }
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(url)
            .dispatcher(Dispatchers.IO)
            .size(imageSize.value.toInt())
            .crossfade(2.seconds.toInt(DurationUnit.MILLISECONDS))
            .build(),
        contentScale = ContentScale.Crop,
        modifier =imageModifier,
        contentDescription = "",
        onState = onStateChange
    )

}

enum class ImageLoadingType{
    Loader, Resize, NoLoader
}

@Preview(showBackground = true)
@Composable
fun ImagePreview() {

    RITheme {
        Column {

            URLImageView(
                url = testImageURL,
                imageSize = 70.dp,
                loaderType = ImageLoadingType.Loader,
            )
            URLImageView(
                url = testImageURL,
                imageSize = 70.dp,
                loaderType = ImageLoadingType.NoLoader,
            )
            Spacer(modifier = Modifier.height(10.dp))
            URLImageView(
                url = testImageURL,
                imageSize = 70.dp,
                loaderType = ImageLoadingType.Resize,
            )
            Spacer(modifier = Modifier.height(10.dp))

        }
    }
}