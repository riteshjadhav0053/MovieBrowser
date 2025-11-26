package com.rijadh.moviebrowser.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.LazyPagingItems
import com.rijadh.moviebrowser.Movie
import com.rijadh.moviebrowser.ui.theme.components.MovieCard
import com.rijadh.moviebrowser.ui.theme.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    viewModel: HomeViewModel,
    onMovieClick: (Int) -> Unit
) {
    val movies = viewModel.popularMovies.collectAsLazyPagingItems()

    MovieListPaging(
        movies = movies,
        onMovieClick = onMovieClick

    )
}

@Composable
fun MovieListPaging(
    movies: LazyPagingItems<Movie>,
    onMovieClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        itemsIndexed(movies.itemSnapshotList.items) { _, movie ->
            MovieCard(movie = movie) {
                onMovieClick(movie.id)
            }
        }
    }
}
