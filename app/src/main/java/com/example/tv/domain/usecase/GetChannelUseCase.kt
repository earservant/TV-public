package com.example.tv.domain.usecase

import com.example.tv.domain.model.Channel
import com.example.tv.domain.repositories.ChannelRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetChannelUseCase @Inject constructor(private val channelRepository: ChannelRepository) {
    fun execute(): Flow<List<Channel>> {
        return channelRepository.getChannels()
    }
}