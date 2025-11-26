package com.rijadh.moviebrowser.data

import com.rijadh.moviebrowser.Movie
import com.rijadh.moviebrowser.util.Constants

// MovieEntity → Movie
fun MovieEntity.toDomain() =
    Movie(
        id = id,
        title = title,
        posterUrl = posterPath?.let { Constants.IMAGE_BASE_URL + it },
        overview = overview,
        rating = rating,
        date = date
    )

// Movie → FavoriteMovieEntity
fun Movie.toFavoriteEntity() =
    FavoriteMovieEntity(
        id = id,
        title = title,
        posterPath = posterUrl?.replace(Constants.IMAGE_BASE_URL, ""),
        overview = overview,
        rating = rating,
        date = date
    )

// FavoriteMovieEntity → Movie
fun FavoriteMovieEntity.toDomain() =
    Movie(
        id = id,
        title = title,
        posterUrl = posterPath?.let { Constants.IMAGE_BASE_URL + it },
        overview = overview,
        rating = rating,
        date = date
    )
