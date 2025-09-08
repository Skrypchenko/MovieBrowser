package com.skrypchenko.moviebrowser.data.repository

import com.skrypchenko.moviebrowser.data.api.ApiClient
import com.skrypchenko.moviebrowser.data.api.ApiConfig
import com.skrypchenko.moviebrowser.data.demo.DemoData
import com.skrypchenko.moviebrowser.data.database.FavoriteMovieDao
import com.skrypchenko.moviebrowser.data.model.FavoriteMovie
import com.skrypchenko.moviebrowser.data.model.Movie
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow

class MovieRepository(
    private val favoriteMovieDao: FavoriteMovieDao
) {
    private val apiService = ApiClient.movieApiService
    private val apiKey = ApiClient.getApiKey()
    
    suspend fun getPopularMovies(page: Int = 1): Result<List<Movie>> {
        return if (ApiConfig.USE_DEMO_DATA || apiKey == "YOUR_API_KEY_HERE") {
            // Используем демо данные
            delay(1000) // Имитируем задержку сети
            Result.success(DemoData.demoMovies)
        } else {
            try {
                val response = apiService.getPopularMovies(apiKey, page)
                if (response.isSuccessful) {
                    Result.success(response.body()?.results ?: emptyList())
                } else {
                    Result.failure(Exception("Failed to fetch movies: ${response.code()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun getTopRatedMovies(page: Int = 1): Result<List<Movie>> {
        return if (ApiConfig.USE_DEMO_DATA || apiKey == "YOUR_API_KEY_HERE") {
            delay(1000)
            Result.success(DemoData.demoMovies.shuffled())
        } else {
            try {
                val response = apiService.getTopRatedMovies(apiKey, page)
                if (response.isSuccessful) {
                    Result.success(response.body()?.results ?: emptyList())
                } else {
                    Result.failure(Exception("Failed to fetch movies: ${response.code()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun getNowPlayingMovies(page: Int = 1): Result<List<Movie>> {
        return if (ApiConfig.USE_DEMO_DATA || apiKey == "YOUR_API_KEY_HERE") {
            delay(1000)
            Result.success(DemoData.demoMovies.shuffled())
        } else {
            try {
                val response = apiService.getNowPlayingMovies(apiKey, page)
                if (response.isSuccessful) {
                    Result.success(response.body()?.results ?: emptyList())
                } else {
                    Result.failure(Exception("Failed to fetch movies: ${response.code()}"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
    
    suspend fun getMovieById(movieId: Int): Result<Movie?> {
        return if (ApiConfig.USE_DEMO_DATA || apiKey == "YOUR_API_KEY_HERE") {
            delay(500) // Имитируем задержку сети
            val movie = DemoData.demoMovies.find { it.id == movieId }
            Result.success(movie)
        } else {
            // TODO: Добавить API метод для получения фильма по ID
            Result.success(null)
        }
    }
    
    fun getAllFavoriteMovies(): Flow<List<FavoriteMovie>> {
        return favoriteMovieDao.getAllFavoriteMovies()
    }
    
    suspend fun isMovieFavorite(movieId: Int): Boolean {
        return favoriteMovieDao.isMovieFavorite(movieId)
    }
    
    suspend fun addToFavorites(movie: Movie) {
        val favoriteMovie = FavoriteMovie(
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
        favoriteMovieDao.insertFavoriteMovie(favoriteMovie)
    }
    
    suspend fun removeFromFavorites(movieId: Int) {
        favoriteMovieDao.deleteFavoriteMovieById(movieId)
    }
}
