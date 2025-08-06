package com.example.tv.domain.model

data class Channel (
    val id: Int,
    val image: String,
    val name: String,
    val currentProgram: String,
    val remainingTime: String,
    val progress: Int,
    val url: String,
)

