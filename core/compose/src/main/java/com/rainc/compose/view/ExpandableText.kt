package com.rainc.compose.view

import androidx.compose.animation.core.*
import androidx.compose.foundation.Indication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.height
import androidx.compose.material.LocalTextStyle
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalFontFamilyResolver
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ExpandableText(
    text: CharSequence,
    modifier: Modifier = Modifier,
    maxLines: Int = 3,
    suffix: AnnotatedString = AnnotatedString("..."),
    textStyle: TextStyle = LocalTextStyle.current,
    animationSpec: AnimationSpec<Int> = spring(visibilityThreshold = 10),
    indication: Indication? = null,
) {
    var isExpanded by rememberSaveable {
        mutableStateOf(false)
    }

    ExpandableText(
        text = text,
        isExpanded = isExpanded,
        modifier = modifier.clickable(
            indication = indication,
            interactionSource = remember { MutableInteractionSource() },
            onClick = {
                isExpanded = isExpanded.not()
            }
        ),
        maxLines = maxLines,
        suffix = suffix,
        textStyle = textStyle,
        animationSpec = animationSpec
    )
}

@OptIn(ExperimentalTextApi::class)
@Composable
fun ExpandableText(
    text: CharSequence,
    isExpanded: Boolean,
    modifier: Modifier = Modifier,
    maxLines: Int = 3,
    suffix: AnnotatedString = AnnotatedString("..."),
    textStyle: TextStyle = LocalTextStyle.current,
    animationSpec: AnimationSpec<Int> = spring(visibilityThreshold = 10),
) {
    BoxWithConstraints(modifier = modifier) {
        val density = LocalDensity.current
        val fontFamilyResolver = LocalFontFamilyResolver.current
        val layoutDirection = LocalLayoutDirection.current

        val textMeasurer = rememberTextMeasurer(cacheSize = 0)

        val (expandedText, expandedTextSize) = remember(
            text,
            textStyle,
            density,
            fontFamilyResolver,
            layoutDirection
        ) {
            val expandedText = if (text is AnnotatedString) text else AnnotatedString(text.toString())

            val expandedTextSize = textMeasurer.measure(
                text = expandedText,
                style = textStyle,
                constraints = constraints,
            ).size

            expandedText to expandedTextSize
        }

        val (collapsedText, collapsedTextSize) = remember(
            text,
            suffix,
            textStyle,
            maxLines,
            density,
            fontFamilyResolver,
            layoutDirection
        ) {
            val textLayoutResult = textMeasurer.measure(
                text = expandedText,
                maxLines = maxLines,
                style = textStyle,
                constraints = constraints,
            )

            if (textLayoutResult.hasVisualOverflow.not()) {
                return@remember expandedText to textLayoutResult.size
            }

            val textCutByMaxLines =
                text.take(textLayoutResult.getLineEnd(textLayoutResult.lineCount - 1) - suffix.length)
                    .trim()
                    .toString()

            println(textCutByMaxLines)

            val collapsedText = buildAnnotatedString {
                append(textCutByMaxLines)
                append(suffix)
            }

            collapsedText to textLayoutResult.size
        }

        val heightAnimatable = remember(
            expandedTextSize,
            collapsedTextSize
        ) {
            Animatable(
                initialValue = if (isExpanded) expandedTextSize.height else collapsedTextSize.height,
                typeConverter = Int.VectorConverter
            )
        }

        var textToDisplay by remember(text, suffix) {
            mutableStateOf(if (isExpanded) expandedText else collapsedText)
        }

        val height = with(density) {
            heightAnimatable.value.toDp()
        }

        Text(
            text = textToDisplay,
            style = textStyle,
            modifier = Modifier.height(height)
        )

        LaunchedEffect(isExpanded, textToDisplay, heightAnimatable, block = {
            if (isExpanded) {
                textToDisplay = expandedText
                heightAnimatable.animateTo(expandedTextSize.height, animationSpec = animationSpec)
            } else {
                heightAnimatable.animateTo(collapsedTextSize.height, animationSpec = animationSpec)
                textToDisplay = collapsedText
            }
        })
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
fun ExpandableTextPreview() {
    val suffix by remember {
        mutableStateOf(AnnotatedString("...", spanStyle = SpanStyle(color = Color.Red)))
    }

    ExpandableText(
        text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Integer eget magna non libero dictum hendrerit in nec massa. Curabitur dapibus tortor nec ligula porta, non vestibulum purus consequat. Vivamus porttitor neque a risus lobortis iaculis. Aenean porta enim in massa euismod faucibus. Sed aliquet sem nec consequat efficitur. Morbi eu imperdiet est. Vestibulum lacinia, erat et accumsan tempor, odio diam facilisis diam, at posuere neque felis vitae dui. Integer gravida odio id purus lacinia, eget feugiat ligula aliquam. Fusce augue turpis, pretium eu metus a, placerat ultrices nibh. Nullam finibus volutpat sapien sed consequat. Ut ac dictum sem. Duis at ipsum quis enim dapibus malesuada. Curabitur ut massa arcu. Lorem ipsum dolor sit amet, consectetur adipiscing elit. Integer eget magna non libero dictum hendrerit in nec massa. Curabitur dapibus tortor nec ligula porta, non vestibulum purus consequat. Vivamus porttitor neque a risus lobortis iaculis. Aenean porta enim in massa euismod faucibus. Sed aliquet sem nec consequat efficitur. Morbi eu imperdiet est. Vestibulum lacinia, erat et accumsan tempor, odio diam facilisis diam, at posuere neque felis vitae dui. Integer gravida odio id purus lacinia, eget feugiat ligula aliquam. Fusce augue turpis, pretium eu metus a, placerat ultrices nibh. Nullam finibus volutpat sapien sed consequat. Ut ac dictum sem. Duis at ipsum quis enim dapibus malesuada. Curabitur ut massa arcu.",
        suffix = suffix
    )
}

