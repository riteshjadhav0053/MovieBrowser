package com.rijadh.moviebrowser.data

import androidx.paging.PagingSource
import androidx.room.*

@Dao
interface MovieDao {

    // For Paging popular/search results
    @Query("SELECT * FROM movies")
    fun getMoviesPaging(): PagingSource<Int, MovieEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovies(movies: List<MovieEntity>)

    @Query("DELETE FROM movies")
    suspend fun clearMovies()

    @Query("SELECT * FROM movies WHERE id = :id LIMIT 1")
    suspend fun getMovieById(id: Int): MovieEntity?
}

@Dao
interface FavoriteDao {

    @Query("SELECT * FROM favorites")
    suspend fun getFavorites(): List<FavoriteMovieEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToFavorites(movie: FavoriteMovieEntity)

    @Delete
    suspend fun removeFromFavorites(movie: FavoriteMovieEntity)

    @Query("DELETE FROM favorites")
    suspend fun clearAllFavorites()

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE id = :id)")
    suspend fun isFavorite(id: Int): Boolean
}
