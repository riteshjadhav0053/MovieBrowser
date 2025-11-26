package com.rijadh.moviebrowser.ui.theme.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.rijadh.moviebrowser.Movie
import com.rijadh.moviebrowser.data.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: MovieRepository
) : ViewModel() {

    private val _query = MutableStateFlow("")
    val query: StateFlow<String> = _query.asStateFlow()

    private val _selectedGenre = MutableStateFlow<Int?>(null)
    val selectedGenre = _selectedGenre.asStateFlow()

    private val empty = PagingData.empty<Movie>()

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    val results: StateFlow<PagingData<Movie>> =
        combine(_query, _selectedGenre) { q, genre ->
            Pair(q, genre)
        }
            .debounce(300)
            .flatMapLatest { (q, genre) ->

                // 🔥 If category selected → ignore search, load category movies
                if (genre != null) {
                    return@flatMapLatest repository.getMoviesByGenre(genre)
                }

                // 🔥 If no text → show empty list
                if (q.isBlank()) {
                    return@flatMapLatest flowOf(PagingData.empty())
                }

                // 🔥 Text search
                repository.searchMovies(q)
            }
            .cachedIn(viewModelScope)
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                PagingData.empty()
            )

    fun onQueryChanged(newQuery: String) {
        _query.value = newQuery
        _selectedGenre.value = null   // Clear category when typing
    }

    fun selectGenre(id: Int) {
        _selectedGenre.value = id
        _query.value = ""             // Clear text when selecting a category
    }

    fun clearSearch() {
        _query.value = ""
        _selectedGenre.value = null   // Clear chip selection
    }
}


