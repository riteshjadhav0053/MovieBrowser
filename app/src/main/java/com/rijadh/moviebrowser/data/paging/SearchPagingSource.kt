package com.rijadh.moviebrowser.data.paging


import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.rijadh.moviebrowser.Movie
import com.rijadh.moviebrowser.api.TmdbApi
import com.rijadh.moviebrowser.toDomain

class SearchPagingSource(
    private val api: TmdbApi,
    private val query: String
) : PagingSource<Int, Movie>() {

    override fun getRefreshKey(state: PagingState<Int, Movie>): Int? {
        return state.anchorPosition
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Movie> {
        val page = params.key ?: 1

        return try {
            val response = api.searchMovies(query = query, page = page)
            val movies = response.results.map { it.toDomain() }

            LoadResult.Page(
                data = movies,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (page < response.totalPages) page + 1 else null
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
