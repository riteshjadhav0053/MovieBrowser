package com.rijadh.moviebrowser.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.compose.collectAsLazyPagingItems
import com.rijadh.moviebrowser.ui.theme.components.CategoryChips
import com.rijadh.moviebrowser.ui.theme.components.MovieCard
import com.rijadh.moviebrowser.ui.theme.viewmodel.SearchViewModel

@Composable
fun SearchScreen(
    viewModel: SearchViewModel,
    onMovieClick: (Int) -> Unit
) {
    val query by viewModel.query.collectAsState()
    val selectedGenre by viewModel.selectedGenre.collectAsState()
    val results = viewModel.results.collectAsLazyPagingItems()

    val genres = listOf(
        28 to "Action",
        35 to "Comedy",
        18 to "Drama",
        27 to "Horror",
        10749 to "Romance"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        OutlinedTextField(
            value = query,
            onValueChange = { viewModel.onQueryChanged(it) },
            label = { Text("Search movies...") },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    IconButton(onClick = { viewModel.clearSearch() }) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = "Clear",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

            },
            modifier = Modifier.fillMaxWidth()
        )

        CategoryChips(
            genres = genres,
            selectedGenre = selectedGenre,
            onGenreSelected = { viewModel.selectGenre(it) }
        )

        Spacer(Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {

            items(results.itemCount) { index ->
                val movie = results[index]
                if (movie != null) {
                    MovieCard(movie = movie) {
                        onMovieClick(movie.id)
                    }
                }
            }

        }
    }
}
