package com.skrypchenko.moviebrowser.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skrypchenko.moviebrowser.data.model.Movie
import com.skrypchenko.moviebrowser.data.model.MovieItem
import com.skrypchenko.moviebrowser.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MovieDetailViewModel(
    private val repository: MovieRepository
) : ViewModel() {
    
    private val _isFavorite = MutableStateFlow(false)
    val isFavorite: StateFlow<Boolean> = _isFavorite.asStateFlow()
    
    private val _movie = MutableStateFlow<Movie?>(null)
    val movie: StateFlow<Movie?> = _movie.asStateFlow()
    
    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()
    
    fun loadMovie(movieId: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            repository.getMovieById(movieId).fold(
                onSuccess = { movie ->
                    _movie.value = movie
                    _isLoading.value = false
                    if (movie != null) {
                        _isFavorite.value = repository.isMovieFavorite(movieId)
                    }
                },
                onFailure = { error ->
                    _error.value = error.message
                    _isLoading.value = false
                }
            )
        }
    }
    
    fun checkIfFavorite(movieId: Int) {
        viewModelScope.launch {
            _isFavorite.value = repository.isMovieFavorite(movieId)
        }
    }
    
    fun toggleFavorite(movie: MovieItem) {
        viewModelScope.launch {
            val currentFavoriteState = _isFavorite.value
            if (currentFavoriteState) {
                repository.removeFromFavorites(movie.id)
                _isFavorite.value = false
            } else {
                // Преобразуем MovieItem в Movie для сохранения
                val movieToSave = Movie(
                    id = movie.id,
                    title = movie.title,
                    overview = movie.overview,
                    posterPath = movie.posterPath,
                    releaseDate = movie.releaseDate,
                    voteAverage = movie.voteAverage,
                    backdropPath = movie.backdropPath,
                    adult = movie.adult,
                    originalLanguage = movie.originalLanguage,
                    originalTitle = movie.originalTitle,
                    popularity = movie.popularity,
                    hasVideo = movie.hasVideo,
                    voteCount = movie.voteCount
                )
                repository.addToFavorites(movieToSave)
                _isFavorite.value = true
            }
        }
    }
}
