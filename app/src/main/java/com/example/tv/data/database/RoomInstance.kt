package com.example.tv.data.database

import android.content.Context
import androidx.room.Room

object RoomInstance {
    private var instance: AppDatabase? = null
    private const val DATABASE_NAME = "database"

    fun getInstance(context: Context): AppDatabase {
        if (instance != null) {
            return instance!!
        } else {
            instance = Room.databaseBuilder(
                context,
                AppDatabase::class.java,
                DATABASE_NAME
            ).build()
            return instance!!
        }
    }
}