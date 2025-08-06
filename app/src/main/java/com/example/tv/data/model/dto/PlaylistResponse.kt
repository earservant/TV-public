package com.example.tv.data.model.dto

import com.google.gson.annotations.SerializedName

data class PlaylistResponse(
    @SerializedName("channels")
    val channels: List<ChannelResponse>
)