package com.example.tv.data.datasource

import com.example.tv.data.database.ChannelsDao
import com.example.tv.data.model.dao.ChannelEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LocalChannelDataSource @Inject constructor(
    private val channelsDao: ChannelsDao,
) {
    fun getLocalChannels(): Flow<List<ChannelEntity>> {
        return channelsDao.getChannels()
    }
}