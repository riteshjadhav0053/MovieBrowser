package com.rijadh.moviebrowser

import com.rijadh.moviebrowser.data.MovieEntity
import com.rijadh.moviebrowser.util.Constants


fun MovieDto.toDomain(): Movie =
    Movie(
        id = id,
        title = title,
        posterUrl = posterPath?.let { Constants.IMAGE_BASE_URL + it },
        overview = overview,
        rating = rating,
        date = date
    )

fun MovieDto.toEntity(): MovieEntity =
    MovieEntity(
        id = id,
        title = title,
        posterPath = posterPath,
        overview = overview,
        rating = rating,
        date = date
    )

fun MovieEntity.toDomain(): Movie =
    Movie(
        id = id,
        title = title,
        posterUrl = posterPath?.let { Constants.IMAGE_BASE_URL + it },
        overview = overview,
        rating = rating,
        date = date
    )
