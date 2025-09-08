package com.skrypchenko.moviebrowser.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.skrypchenko.moviebrowser.di.AppContainer
import com.skrypchenko.moviebrowser.ui.screen.FavoriteMoviesScreen
import com.skrypchenko.moviebrowser.ui.screen.MovieDetailScreen
import com.skrypchenko.moviebrowser.ui.screen.MovieListScreen

@Composable
fun MovieNavigation(navController: NavHostController, appContainer: AppContainer) {
    NavHost(
        navController = navController,
        startDestination = Screen.MovieList.route
    ) {
        composable(Screen.MovieList.route) {
            MovieListScreen(
                onMovieClick = { movieId ->
                    navController.navigate(Screen.MovieDetail.createRoute(movieId))
                },
                appContainer = appContainer
            )
        }
        
        composable(Screen.FavoriteMovies.route) {
            FavoriteMoviesScreen(
                onMovieClick = { movieId ->
                    navController.navigate(Screen.MovieDetail.createRoute(movieId))
                },
                appContainer = appContainer
            )
        }
        
        composable(
            route = Screen.MovieDetail.route,
            arguments = Screen.MovieDetail.arguments
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getInt("movieId") ?: 0
            MovieDetailScreen(
                movieId = movieId,
                onNavigateBack = {
                    navController.popBackStack()
                },
                appContainer = appContainer
            )
        }
    }
}
