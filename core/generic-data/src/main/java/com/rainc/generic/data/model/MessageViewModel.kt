package com.rainc.generic.data.model

import com.rainc.generic.data.tools.EMPTY_STRING

data class MessageViewModel(
    val id:String,
    val text: String = EMPTY_STRING,
    val timestamp:Long,
    val author: MessageAuthor,
    val formattedDate: String,
    val source: MessageSource
)
