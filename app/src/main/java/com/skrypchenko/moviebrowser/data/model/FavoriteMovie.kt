package com.skrypchenko.moviebrowser.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_movies")
data class FavoriteMovie(
    @PrimaryKey
    override val id: Int,
    override val title: String,
    override val overview: String,
    override val posterPath: String?,
    override val releaseDate: String?,
    override val voteAverage: Double,
    override val backdropPath: String?,
    override val adult: Boolean = false,
    override val originalLanguage: String? = null,
    override val originalTitle: String? = null,
    override val popularity: Double = 0.0,
    override val hasVideo: Boolean = false,
    override val voteCount: Int = 0,
    val addedToFavoritesAt: Long = System.currentTimeMillis()
) : MovieItem
