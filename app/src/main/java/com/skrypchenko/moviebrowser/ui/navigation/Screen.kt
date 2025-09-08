package com.skrypchenko.moviebrowser.ui.navigation

import androidx.navigation.NamedNavArgument
import androidx.navigation.NavType
import androidx.navigation.navArgument

sealed class Screen(
    val route: String,
    val arguments: List<NamedNavArgument> = emptyList()
) {
    object MovieList : Screen("movie_list")
    object FavoriteMovies : Screen("favorite_movies")
    object MovieDetail : Screen(
        route = "movie_detail/{movieId}",
        arguments = listOf(
            navArgument("movieId") {
                type = NavType.IntType
            }
        )
    ) {
        fun createRoute(movieId: Int) = "movie_detail/$movieId"
    }
}
