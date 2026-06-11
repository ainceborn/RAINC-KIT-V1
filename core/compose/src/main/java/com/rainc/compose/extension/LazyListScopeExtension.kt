package com.rainc.compose.extension

import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable

inline fun <T> LazyListScope.itemsWithIsLastHandle(
    items: List<T>,
    noinline key: ((index: Int, item: T) -> Any)? = null,
    crossinline contentType: (index: Int, item: T) -> Any? = { _, _ -> null },
    crossinline itemContent: @Composable LazyItemScope.(item: T, isLast:Boolean) -> Unit
){
    val lastIndex = items.lastIndex

    itemsIndexed(
        items = items,
        key= key,
        contentType = contentType,
    ){ index, value ->
        itemContent.invoke(this, value, index == lastIndex)
    }
}