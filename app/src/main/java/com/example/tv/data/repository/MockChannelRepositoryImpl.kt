package com.example.tv.data.repository

import com.example.tv.domain.model.Channel
import com.example.tv.domain.repositories.ChannelRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class MockChannelRepositoryImpl : ChannelRepository {
    override suspend fun getLocalChannels(): List<Channel> {
        TODO("Not yet implemented")
    }

    override fun getChannels(): Flow<List<Channel>> {
        return flowOf(listOf())
    }
}