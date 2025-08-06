package com.example.tv.data.datasource

import android.util.Log
import com.example.tv.data.database.AppDatabase
import com.example.tv.data.model.utils.toChannelEntity
import com.example.tv.data.network.PlaylistApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

private const val NETWORK_CHANNEL_DATA_SOURCE = "network_channel_data_source"

class NetworkChannelDataSource @Inject constructor(
    private val apiService: PlaylistApiService,
    private val appDatabase: AppDatabase,
) {
suspend fun requestChannel() {
    try {
        val response = apiService.getPlaylist()
        if (!response.isSuccessful) {
            Log.e(NETWORK_CHANNEL_DATA_SOURCE, "Response unsuccessful: ${response.errorBody()?.string()}")
            return
        }

        val playlistResponse = response.body()
        Log.d(NETWORK_CHANNEL_DATA_SOURCE, "Получен ответ: $playlistResponse")

        if (playlistResponse?.channels != null) {
            val channelsToInsert = playlistResponse.channels.toChannelEntity()
            Log.d(NETWORK_CHANNEL_DATA_SOURCE, "Channels to insert: $channelsToInsert")
            withContext(Dispatchers.IO) { // Перемещаем в фоновый поток
                appDatabase.channelsDao().insert(channelsToInsert)
                val savedChannels = appDatabase.channelsDao().getChannels()
                Log.d(NETWORK_CHANNEL_DATA_SOURCE, "Saved channels: $savedChannels")
            }
        } else {
            Log.e(NETWORK_CHANNEL_DATA_SOURCE, "Playlist response or channels is null")
        }
    } catch (e: Exception) {
        Log.e(NETWORK_CHANNEL_DATA_SOURCE, "requestChannel error: ${e.message}", e)
    }
}
}

