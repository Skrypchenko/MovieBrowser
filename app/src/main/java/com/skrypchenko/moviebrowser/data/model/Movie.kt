package com.skrypchenko.moviebrowser.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "movies")
data class Movie(
    @PrimaryKey
    override val id: Int,
    override val title: String,
    override val overview: String,
    @SerializedName("poster_path")
    override val posterPath: String?,
    @SerializedName("release_date")
    override val releaseDate: String?,
    @SerializedName("vote_average")
    override val voteAverage: Double,
    @SerializedName("backdrop_path")
    override val backdropPath: String?,
    override val adult: Boolean = false,
    @SerializedName("original_language")
    override val originalLanguage: String? = null,
    @SerializedName("original_title")
    override val originalTitle: String? = null,
    override val popularity: Double = 0.0,
    @SerializedName("video")
    override val hasVideo: Boolean = false,
    @SerializedName("vote_count")
    override val voteCount: Int = 0
) : MovieItem

data class MovieResponse(
    val page: Int,
    val results: List<Movie>,
    @SerializedName("total_pages")
    val totalPages: Int,
    @SerializedName("total_results")
    val totalResults: Int
)
