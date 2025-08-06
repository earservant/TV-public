package com.example.tv.data.repository

import com.example.tv.data.datasource.LocalChannelDataSource
import com.example.tv.data.datasource.NetworkChannelDataSource
import com.example.tv.data.model.utils.toDomain
import com.example.tv.domain.model.Channel
import com.example.tv.domain.repositories.ChannelRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ChannelRepositoryImpl @Inject constructor(
    private val networkDataSource: NetworkChannelDataSource,
    private val localChannelDataSource: LocalChannelDataSource,
) : ChannelRepository {
    override suspend fun getLocalChannels(): List<Channel> {
        val channelsFlow = localChannelDataSource.getLocalChannels()
        var channels = channelsFlow.first()

        if (channels.isEmpty()) {
            networkDataSource.requestChannel() // Запрос к сети
            channels = localChannelDataSource.getLocalChannels().first() // Повторный запрос данных
        }
        return channels.toDomain()
    }

    override fun getChannels(): Flow<List<Channel>> {
        return localChannelDataSource.getLocalChannels().map { channelsEntities ->
            if (channelsEntities.isEmpty()) {
                networkDataSource.requestChannel()
            }
            return@map channelsEntities.toDomain()
        }
    }
}

