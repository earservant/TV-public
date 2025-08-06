package com.example.tv.presentation.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.bumptech.glide.Glide.init
import com.example.tv.domain.usecase.GetChannelUseCase
import com.example.tv.presentation.ui.fragments.states.ChannelListUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChannelListViewModel @Inject constructor(private val getChannelUseCase: GetChannelUseCase) : ViewModel() {
    //LiveData для отслеживания текущего состояния UI
    private val _uiState = MutableStateFlow<ChannelListUiState>(ChannelListUiState.Loading)
    val uiState: StateFlow<ChannelListUiState> get() = _uiState

    init {
        //Попытка получения данных, в случае успеха получаем Data, в случае не успеха стейт с ошибкой
        viewModelScope.launch {
            getChannelUseCase.execute().collect {
                _uiState.value = ChannelListUiState.Data(it)
            }
        }
    }
}