package com.example.tv.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.tv.data.model.dao.ChannelEntity

@Database(entities = [ChannelEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun channelsDao(): ChannelsDao
}