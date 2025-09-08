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

class MovieListViewModel(
    private val repository: MovieRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(MovieListUiState())
    val uiState: StateFlow<MovieListUiState> = _uiState.asStateFlow()
    
    private val _movies = MutableStateFlow<List<Movie>>(emptyList())
    val movies: StateFlow<List<Movie>> = _movies.asStateFlow()
    
    private val _favoriteMovieIds = MutableStateFlow<Set<Int>>(emptySet())
    val favoriteMovieIds: StateFlow<Set<Int>> = _favoriteMovieIds.asStateFlow()
    
    init {
        loadMovies()
        loadFavoriteMovieIds()
    }
    
    private fun loadFavoriteMovieIds() {
        viewModelScope.launch {
            repository.getAllFavoriteMovies().collect { favoriteMovies ->
                _favoriteMovieIds.value = favoriteMovies.map { it.id }.toSet()
            }
        }
    }
    
    fun loadMovies() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            repository.getPopularMovies().fold(
                onSuccess = { movieList ->
                    _movies.value = movieList
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = null
                    )
                },
                onFailure = { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = error.message
                    )
                }
            )
        }
    }
    
    fun refreshMovies() {
        loadMovies()
    }
    
    fun toggleFavorite(movie: MovieItem) {
        viewModelScope.launch {
            val isFavorite = repository.isMovieFavorite(movie.id)
            if (isFavorite) {
                repository.removeFromFavorites(movie.id)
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
            }
        }
    }
    
    fun isMovieFavorite(movieId: Int): Boolean {
        return _favoriteMovieIds.value.contains(movieId)
    }
}

data class MovieListUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val favoriteMovieIds: Set<Int> = emptySet()
)
