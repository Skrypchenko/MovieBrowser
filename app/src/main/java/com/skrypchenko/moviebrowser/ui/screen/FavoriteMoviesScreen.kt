package com.skrypchenko.moviebrowser.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.skrypchenko.moviebrowser.di.AppContainer
import com.skrypchenko.moviebrowser.ui.components.LoadingIndicator
import com.skrypchenko.moviebrowser.ui.components.MovieCard
import com.skrypchenko.moviebrowser.ui.viewmodel.FavoriteMoviesViewModel
import com.skrypchenko.moviebrowser.ui.viewmodel.ViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteMoviesScreen(
    onMovieClick: (Int) -> Unit,
    appContainer: AppContainer
) {
    val viewModel: FavoriteMoviesViewModel = viewModel(
        factory = ViewModelFactory(appContainer.movieRepository)
    )
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val favoriteMovies by viewModel.favoriteMovies.collectAsStateWithLifecycle()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Избранные фильмы") }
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
                    LoadingIndicator(message = "Загрузка избранных фильмов...")
                }
                
                uiState.isEmpty -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "У вас пока нет избранных фильмов",
                            style = MaterialTheme.typography.titleLarge,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(16.dp)
                        )
                        Text(
                            text = "Добавьте фильмы в избранное, нажав на звездочку",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
                
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(favoriteMovies) { movie ->
                            MovieCard(
                                movie = movie,
                                isFavorite = true,
                                onMovieClick = onMovieClick,
                                onFavoriteClick = { viewModel.removeFromFavorites(movie.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}
