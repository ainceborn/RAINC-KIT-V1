package com.rainc.compose.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.rainc.compose.tools.testImageURL
import com.rainc.compose.view.model.ImageBorder
import com.rainc.theme.RITheme

@Composable
fun RounderImage(
    url:String,
    borderColor: Color = Color.Gray,
    imageSize:Dp,
    borderSize:Dp,
    loaderType: ImageLoadingType,
    onClick: (()-> Unit)? = null){

    URLImageView(
        url = url,
        imageSize = imageSize,
        loaderType = loaderType,
        border = ImageBorder(
            borderSize = borderSize,
            borderColor = borderColor,
            shape = CircleShape
        ),
        onClick = onClick
    )
}

@Preview(showBackground = true)
@Composable
fun RounderImagePreview() {
    RITheme {
        Column {

            Spacer(modifier = Modifier.height(20.dp))

            RounderImage(
                url = testImageURL,
                imageSize = 70.dp,
                borderSize = 3.dp,
                loaderType = ImageLoadingType.Loader,
            )

            Spacer(modifier = Modifier.height(20.dp))

            RounderImage(
                url = testImageURL,
                imageSize = 70.dp,
                borderSize = 3.dp,
                loaderType = ImageLoadingType.NoLoader
            )

            Spacer(modifier = Modifier.height(20.dp))

            RounderImage(
                url = testImageURL,
                imageSize = 70.dp,
                borderSize = 3.dp,
                loaderType = ImageLoadingType.Resize
            )

        }
    }
}
