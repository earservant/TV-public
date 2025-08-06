package com.example.tv.data.model.utils

import com.example.tv.data.model.dao.ChannelEntity
import com.example.tv.data.model.dto.ChannelResponse
import com.example.tv.domain.model.Channel

fun List<ChannelResponse>.toChannelEntity(): List<ChannelEntity> {
    return this.map {
        ChannelEntity(
            id = it.id,
            name = it.name,
            image = it.image ?: "",
            url = it.url,
        )
    }
}

fun List<ChannelEntity>.toDomain(): List<Channel> {
    return this.map {
        Channel(
            id = it.id,
            image = it.image,
            name = it.name,
            currentProgram = "ProgramTest",
            remainingTime = "69",
            progress = 69,
            url = it.url,
        )
    }
}