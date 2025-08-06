package com.example.tv.data.model.dto

import com.google.gson.annotations.SerializedName

data class ChannelResponse(
    @SerializedName("image")
    val image: String?,
    @SerializedName("name_ru")
    val name: String,
    @SerializedName("our_id")
    val id: Int,
    @SerializedName("url")
    val url: String,
)