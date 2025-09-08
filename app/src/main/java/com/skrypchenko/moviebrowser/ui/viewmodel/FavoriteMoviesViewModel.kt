package com.skrypchenko.moviebrowser.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skrypchenko.moviebrowser.data.model.FavoriteMovie
import com.skrypchenko.moviebrowser.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class FavoriteMoviesViewModel(
    private val repository: MovieRepository
) : ViewModel() {
    
    private val _favoriteMovies = MutableStateFlow<List<FavoriteMovie>>(emptyList())
    val favoriteMovies: StateFlow<List<FavoriteMovie>> = _favoriteMovies.asStateFlow()
    
    private val _uiState = MutableStateFlow(FavoriteMoviesUiState())
    val uiState: StateFlow<FavoriteMoviesUiState> = _uiState.asStateFlow()
    
    init {
        loadFavoriteMovies()
    }
    
    private fun loadFavoriteMovies() {
        viewModelScope.launch {
            repository.getAllFavoriteMovies().collect { movies ->
                _favoriteMovies.value = movies
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    isEmpty = movies.isEmpty()
                )
            }
        }
    }
    
    fun removeFromFavorites(movieId: Int) {
        viewModelScope.launch {
            repository.removeFromFavorites(movieId)
        }
    }
}

data class FavoriteMoviesUiState(
    val isLoading: Boolean = true,
    val isEmpty: Boolean = false
)
