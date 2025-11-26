package com.rijadh.moviebrowser.ui.theme.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.rijadh.moviebrowser.Movie
import com.rijadh.moviebrowser.data.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    repository: MovieRepository
) : ViewModel() {

    val popularMovies: Flow<PagingData<Movie>> =
        repository.getPopularMovies().cachedIn(viewModelScope)
}
