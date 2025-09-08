package com.skrypchenko.moviebrowser.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.skrypchenko.moviebrowser.di.AppContainer
import com.skrypchenko.moviebrowser.ui.components.ErrorMessage
import com.skrypchenko.moviebrowser.ui.components.LoadingIndicator
import com.skrypchenko.moviebrowser.ui.components.MovieCard
import com.skrypchenko.moviebrowser.ui.viewmodel.MovieListViewModel
import com.skrypchenko.moviebrowser.ui.viewmodel.ViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieListScreen(
    onMovieClick: (Int) -> Unit,
    appContainer: AppContainer
) {
    val viewModel: MovieListViewModel = viewModel(
        factory = ViewModelFactory(appContainer.movieRepository)
    )
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val movies by viewModel.movies.collectAsStateWithLifecycle()
    val favoriteMovieIds by viewModel.favoriteMovieIds.collectAsStateWithLifecycle()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Популярные фильмы") }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                uiState.isLoading -> {
                    LoadingIndicator(message = "Загрузка фильмов...")
                }
                
                uiState.error != null -> {
                    ErrorMessage(
                        message = uiState.error ?: "Неизвестная ошибка",
                        onRetry = { viewModel.refreshMovies() }
                    )
                }
                
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(movies) { movie ->
                            MovieCard(
                                movie = movie,
                                isFavorite = favoriteMovieIds.contains(movie.id),
                                onMovieClick = onMovieClick,
                                onFavoriteClick = { viewModel.toggleFavorite(it) }
                            )
                        }
                    }
                }
            }
        }
    }
}
