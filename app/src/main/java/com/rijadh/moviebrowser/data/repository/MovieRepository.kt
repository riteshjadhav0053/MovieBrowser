package com.rijadh.moviebrowser.data.repository


import androidx.paging.*
import com.rijadh.moviebrowser.CategoryPagingSource
import com.rijadh.moviebrowser.Movie
import com.rijadh.moviebrowser.api.TmdbApi
import com.rijadh.moviebrowser.data.FavoriteDao
import com.rijadh.moviebrowser.data.MovieDao
import com.rijadh.moviebrowser.data.paging.PopularPagingSource
import com.rijadh.moviebrowser.data.paging.SearchPagingSource
import com.rijadh.moviebrowser.data.toDomain
import com.rijadh.moviebrowser.data.toFavoriteEntity
import com.rijadh.moviebrowser.toDomain
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MovieRepository @Inject constructor(
    private val api: TmdbApi,
    private val movieDao: MovieDao,
    private val favoriteDao: FavoriteDao
) {

    fun getMoviesByGenre(genreId: Int): Flow<PagingData<Movie>> =
        Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = { CategoryPagingSource(api, genreId) }
        ).flow


    /** Paging: Popular Movies */
    fun getPopularMovies(): Flow<PagingData<Movie>> =
        Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = {
                PopularPagingSource(api)
            }
        ).flow

    /** Paging: Search Movies */
    fun searchMovies(query: String): Flow<PagingData<Movie>> =
        Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = {
                SearchPagingSource(api, query)
            }
        ).flow

    /** Load Movie Details */
    suspend fun getMovieDetails(id: Int): Movie {
        val dto = api.getMovieDetails(id)
        return dto.toDomain()
    }

    /** Favorites */
    suspend fun addToFavorites(movie: Movie) =
        favoriteDao.addToFavorites(movie.toFavoriteEntity())

    suspend fun removeFromFavorites(movie: Movie) =
        favoriteDao.removeFromFavorites(movie.toFavoriteEntity())

    suspend fun getFavorites(): List<Movie> =
        favoriteDao.getFavorites().map { it.toDomain() }

    suspend fun isFavorite(movieId: Int): Boolean =
        favoriteDao.isFavorite(movieId)

    suspend fun clearFavorites() {
        favoriteDao.clearAllFavorites()
    }

}
