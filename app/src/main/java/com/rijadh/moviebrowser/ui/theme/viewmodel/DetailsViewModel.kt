package com.rijadh.moviebrowser.ui.theme.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rijadh.moviebrowser.Movie
import com.rijadh.moviebrowser.data.repository.MovieRepository
import com.rijadh.moviebrowser.ui.theme.state.MovieDetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<MovieDetailUiState>(MovieDetailUiState.Loading)
    val uiState: StateFlow<MovieDetailUiState> = _uiState

    fun loadMovie(movieId: Int) {
        _uiState.value = MovieDetailUiState.Loading

        viewModelScope.launch {
            try {
                val movie = repository.getMovieDetails(movieId)
                val isFav = repository.isFavorite(movie.id)
                _uiState.value = MovieDetailUiState.Success(movie, isFav)
            } catch (e: Exception) {
                _uiState.value = MovieDetailUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun toggleFavorite(movie: Movie) {
        viewModelScope.launch {
            val successState = _uiState.value as? MovieDetailUiState.Success ?: return@launch
            val currentlyFav = successState.isFavorite

            if (currentlyFav) repository.removeFromFavorites(movie)
            else repository.addToFavorites(movie)

            _uiState.value =
                MovieDetailUiState.Success(movie, !currentlyFav)
        }
    }
}
