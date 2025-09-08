package com.skrypchenko.moviebrowser.di

import android.content.Context
import com.skrypchenko.moviebrowser.data.database.FavoriteMovieDao
import com.skrypchenko.moviebrowser.data.database.MovieDatabase
import com.skrypchenko.moviebrowser.data.repository.MovieRepository

class AppContainer(private val context: Context) {
    
    private val database: MovieDatabase by lazy {
        MovieDatabase.getDatabase(context)
    }
    
    val favoriteMovieDao: FavoriteMovieDao by lazy {
        database.favoriteMovieDao()
    }
    
    val movieRepository: MovieRepository by lazy {
        MovieRepository(favoriteMovieDao)
    }
}
