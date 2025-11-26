package com.rijadh.moviebrowser.ui.theme.screens


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.rijadh.moviebrowser.ui.theme.state.MovieDetailUiState
import com.rijadh.moviebrowser.ui.theme.viewmodel.DetailsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(
    viewModel: DetailsViewModel
) {
    val uiState by viewModel.uiState.collectAsState()

    when (val state = uiState) {

        MovieDetailUiState.Loading -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is MovieDetailUiState.Error -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Error: ${state.message}")
            }
        }

        is MovieDetailUiState.Success -> {
            val movie = state.movie

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {

                item {
                    AsyncImage(
                        model = movie.posterUrl,
                        contentDescription = movie.title,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(400.dp)
                    )

                    Spacer(Modifier.height(16.dp))

                    Text(
                        movie.title,
                        style = MaterialTheme.typography.headlineSmall
                    )

                    Spacer(Modifier.height(8.dp))

                    Text("⭐ ${movie.rating}")

                    Spacer(Modifier.height(16.dp))

                    Text(movie.overview)

                    Spacer(Modifier.height(24.dp))

                    Button(
                        onClick = { viewModel.toggleFavorite(movie) }
                    ) {
                        Text(
                            if (state.isFavorite) "Remove from Favorites"
                            else "Add to Favorites"
                        )
                    }
                }
            }
        }
    }
}

