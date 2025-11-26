package com.rijadh.moviebrowser.di

import com.rijadh.moviebrowser.api.TmdbApi
import com.rijadh.moviebrowser.data.FavoriteDao
import com.rijadh.moviebrowser.data.MovieDao
import com.rijadh.moviebrowser.data.repository.MovieRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideMovieRepository(
        api: TmdbApi,
        movieDao: MovieDao,
        favoriteDao: FavoriteDao
    ): MovieRepository =
        MovieRepository(api, movieDao, favoriteDao)
}
