package com.rijadh.moviebrowser

data class Movie(
    val id: Int,
    val title: String,
    val posterUrl: String?,
    val overview: String,
    val rating: Double,
    val date: String?
)

