package com.example.myapplication.features.movie.domain.repository

import com.example.myapplication.features.movie.domain.model.MovieModel

interface IMovieRepository {
    suspend fun getPopular(): Result<List<MovieModel>>
}
