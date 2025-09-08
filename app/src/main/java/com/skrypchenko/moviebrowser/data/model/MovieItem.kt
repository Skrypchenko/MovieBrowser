package com.skrypchenko.moviebrowser.data.model

interface MovieItem {
    val id: Int
    val title: String
    val overview: String
    val posterPath: String?
    val releaseDate: String?
    val voteAverage: Double
    val backdropPath: String?
    val adult: Boolean
    val originalLanguage: String?
    val originalTitle: String?
    val popularity: Double
    val hasVideo: Boolean
    val voteCount: Int
}
