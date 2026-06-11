package com.rainc.generic.data.model

import java.time.LocalDateTime

data class ConversationViewModel(
    val id:String,
    val name: String,
    val participantIds: List<String>,
    val creationDate: LocalDateTime,
    val creatorId:String
)