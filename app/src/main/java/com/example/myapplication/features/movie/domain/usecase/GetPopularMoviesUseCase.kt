package com.example.myapplication.features.movie.domain.usecase

import com.example.myapplication.features.movie.domain.repository.IMovieRepository

class GetPopularMoviesUseCase(private val repo: IMovieRepository) {
    suspend operator fun invoke() = repo.getPopular()
}
