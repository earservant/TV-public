package com.example.tv.presentation

import android.content.Context
import com.example.tv.data.database.AppDatabase
import com.example.tv.data.database.ChannelsDao
import com.example.tv.data.database.RoomInstance
import com.example.tv.data.datasource.LocalChannelDataSource
import com.example.tv.data.datasource.NetworkChannelDataSource
import com.example.tv.data.network.PlaylistApiService
import com.example.tv.data.network.RetrofitBuilder
import com.example.tv.data.repository.ChannelRepositoryImpl
import com.example.tv.data.repository.MockChannelRepositoryImpl
import com.example.tv.domain.model.Channel
import com.example.tv.domain.repositories.ChannelRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.Flow
import javax.inject.Singleton
@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    fun provideChannelRepository(networkChannelDataSource: NetworkChannelDataSource, localChannelDataSource: LocalChannelDataSource): ChannelRepository {
        return ChannelRepositoryImpl(
            networkDataSource = networkChannelDataSource,
            localChannelDataSource = localChannelDataSource,
        )
    }

    @Provides
    fun provideNetworkChannelDataSource(apiService: PlaylistApiService, db: AppDatabase): NetworkChannelDataSource {
        return NetworkChannelDataSource(
            apiService = apiService,
            appDatabase = db
        )
    }

    @Provides
    fun provideApiService(): PlaylistApiService {
        return RetrofitBuilder.apiService
    }

    @Provides
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return RoomInstance.getInstance(context = context)
    }


    @Provides
    fun provideLocalChannelDataSource(db: AppDatabase): LocalChannelDataSource {
        return LocalChannelDataSource(
            channelsDao = db.channelsDao()
        )
    }
}