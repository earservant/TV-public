package com.example.tv.data.network

import com.example.tv.Constants.AGENT
import com.example.tv.Constants.PLAYLIST
import com.example.tv.Constants.XLHDAGENT
import com.example.tv.data.model.dto.PlaylistResponse
import retrofit2.Response
import retrofit2.http.Header
import retrofit2.http.POST

interface PlaylistApiService {
    // Пример: если API требует передачи кастомного заголовка, например, "x-lhd-agent"
    @POST(PLAYLIST)
    suspend fun getPlaylist(
        @Header(XLHDAGENT) agent: String = AGENT
    ): Response<PlaylistResponse>
}