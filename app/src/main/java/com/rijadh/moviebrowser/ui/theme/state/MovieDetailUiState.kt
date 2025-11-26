package com.rijadh.moviebrowser.ui.theme.state

import com.rijadh.moviebrowser.Movie


sealed class MovieDetailUiState {
    object Loading : MovieDetailUiState()
    data class Success(val movie: Movie, val isFavorite: Boolean) : MovieDetailUiState()
    data class Error(val message: String) : MovieDetailUiState()
}
