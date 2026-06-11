package com.rainc.compose.view.variant

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rainc.compose.tools.variantData

@Composable
fun <T:VariantDataInterface> VariantGridView(variants: List<T>, onClick: (T)->Unit){
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.width(290.dp)
    ){
        items(items = variants){ setupVariant ->
            VariantView(
                variant = setupVariant,
                onClick = onClick
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VariantGridViewPreview(){
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
        VariantGridView(variants = listOf(variantData,variantData,variantData)) {}
    }
}