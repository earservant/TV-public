package com.example.tv.presentation.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bumptech.glide.Glide.init
import com.example.tv.domain.usecase.GetChannelUseCase
import com.example.tv.presentation.ui.fragments.states.PlayerUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val getChannelUseCase: GetChannelUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<PlayerUiState>(PlayerUiState.Loading)
    val uiState: StateFlow<PlayerUiState> = _uiState

    fun init(channelId: Int) {
        viewModelScope.launch {
            getChannelUseCase.execute().collect { channels ->
                // Найти канал по id
                val id = channels.find { it.id == channelId }
                if (id != null && id.url.isNotEmpty()) {
                    _uiState.value = PlayerUiState.Data(id.url)
                } else {
                    _uiState.value = PlayerUiState.Error
                }
            }
        }
    }

}