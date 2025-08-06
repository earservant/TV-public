package com.example.tv.presentation.ui.fragments.states

import com.example.tv.domain.model.Channel

sealed interface ChannelListUiState {
    class Data(val channels: List<Channel>): ChannelListUiState
    object Error : ChannelListUiState
    object Loading : ChannelListUiState
}