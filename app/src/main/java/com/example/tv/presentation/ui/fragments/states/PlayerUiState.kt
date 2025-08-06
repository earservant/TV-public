package com.example.tv.presentation.ui.fragments.states

sealed interface PlayerUiState {
    object Loading : PlayerUiState
    data class Data(val streamUrl: String) : PlayerUiState
    object Error : PlayerUiState
}
