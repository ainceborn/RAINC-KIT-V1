package com.rainc.compose.view.variant

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.contentColorFor
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.CenterHorizontally
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rainc.compose.tools.variantData
import com.rainc.theme.RITheme

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun <T:VariantDataInterface> VariantView(variant: T, onClick: (T)->Unit){
    val backgroundColor = MaterialTheme.colorScheme.primary
    val textColor = if(isSystemInDarkTheme()) contentColorFor(backgroundColor) else MaterialTheme.colorScheme.onSurface

    Card(
        modifier = Modifier
            .size(140.dp),
        shape = RoundedCornerShape(size = 16.dp),
        onClick = {
            onClick.invoke(variant)
        },
        backgroundColor =backgroundColor,
        contentColor = textColor
    ) {
        Box(Modifier.fillMaxSize()) {

            val variantDescription = LocalContext.current.getString(variant.getVariantDescription())
            val variantName = LocalContext.current.getString(variant.getVariantName())

            Column(
                Modifier
                    .width(140.dp)
                    .padding(16.dp)
                    .align(Alignment.Center)) {

                Icon(
                    imageVector = variant.getVariantIcon(),
                    contentDescription = variantDescription,
                    modifier = Modifier
                        .size(40.dp)
                        .align(CenterHorizontally),
                    tint = textColor
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = variantName,
                    style = MaterialTheme.typography.labelMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.align(CenterHorizontally)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VariantViewPreview(){
    RITheme {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
            Row {
                val variants =  listOf(variantData, variantData)
                variants.forEachIndexed { index, setupVariant ->

                    VariantView(
                        variant = setupVariant,
                        onClick = {

                        })

                    if(variants.lastIndex != index){
                        Spacer(modifier = Modifier
                            .height(8.dp)
                            .width(8.dp))
                    }
                }
            }
        }
    }
}