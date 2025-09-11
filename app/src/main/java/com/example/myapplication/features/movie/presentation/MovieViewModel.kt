package com.example.myapplication.features.movie.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.features.movie.domain.model.MovieModel
import com.example.myapplication.features.movie.domain.usecase.GetPopularMoviesUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MovieViewModel(private val usecase: GetPopularMoviesUseCase): ViewModel() {
    sealed class UiState {
        data object Init: UiState()
        data object Loading: UiState()
        data class Success(val data: List<MovieModel>): UiState()
        data class Error(val msg: String): UiState()
    }
    private val _state = MutableStateFlow<UiState>(UiState.Init)
    val state = _state.asStateFlow()

    fun load() {
        viewModelScope.launch(Dispatchers.IO) {
            _state.value = UiState.Loading
            usecase().fold(
                onSuccess = { _state.value = UiState.Success(it) },
                onFailure = { _state.value = UiState.Error(it.message ?: "Error") }
            )
        }
    }
}
