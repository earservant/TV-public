package com.example.tv.data.network

import com.example.tv.Constants.BASE_URL
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitBuilder {
    private val httpClient = OkHttpClient.Builder()
        .build()
    val apiService: PlaylistApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(httpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PlaylistApiService::class.java)
    }
}