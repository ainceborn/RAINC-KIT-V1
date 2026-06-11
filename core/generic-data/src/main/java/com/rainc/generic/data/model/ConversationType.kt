package com.rainc.generic.data.model;

enum class ConversationType() {
    PRIVATE, SECURE, CHANEL, GROUP;

    companion object{
        fun getSupportedTypes():List<ConversationType> = listOf(PRIVATE)
    }
}