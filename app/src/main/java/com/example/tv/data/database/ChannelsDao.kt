package com.example.tv.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.tv.data.model.dao.ChannelEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ChannelsDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(channelsList: List<ChannelEntity>)

    @Query("SELECT * FROM channels")
    fun getChannels(): Flow<List<ChannelEntity>>
}