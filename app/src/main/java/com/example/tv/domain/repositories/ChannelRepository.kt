package com.example.tv.domain.repositories

import com.example.tv.domain.model.Channel
import kotlinx.coroutines.flow.Flow

interface ChannelRepository {
    suspend fun getLocalChannels(): List<Channel>

    fun getChannels(): Flow<List<Channel>>
}