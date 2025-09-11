package com.example.myapplication.features.movie.data.repository

import com.example.myapplication.features.movie.data.datasource.MovieRemoteDataSource
import com.example.myapplication.features.movie.domain.model.MovieModel
import com.example.myapplication.features.movie.domain.repository.IMovieRepository

class MovieRepository(private val ds: MovieRemoteDataSource): IMovieRepository {
    override suspend fun getPopular(): Result<List<MovieModel>> {
        return ds.getPopular().map { dto ->
            dto.results.map {
                MovieModel(id = it.id, title = it.title, posterPath = it.posterPath)
            }
        }
    }
}
