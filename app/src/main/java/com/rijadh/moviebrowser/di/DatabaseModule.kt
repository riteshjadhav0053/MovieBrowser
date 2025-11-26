package com.rijadh.moviebrowser.di

import android.content.Context
import androidx.room.Room
import com.rijadh.moviebrowser.data.FavoriteDao
import com.rijadh.moviebrowser.data.MovieDao
import com.rijadh.moviebrowser.data.MovieDatabase
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import dagger.Provides
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): MovieDatabase =
        Room.databaseBuilder(
            context,
            MovieDatabase::class.java,
            "movie_db"
        ).build()

    @Provides
    @Singleton
    fun provideMovieDao(db: MovieDatabase): MovieDao = db.movieDao()

    @Provides
    @Singleton
    fun provideFavoriteDao(db: MovieDatabase): FavoriteDao = db.favoriteDao()
}
