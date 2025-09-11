package com.example.myapplication.features.movie.data.datasource

import com.example.myapplication.features.movie.data.api.MovieService
import com.example.myapplication.features.movie.data.api.dto.MovieListDto

class MovieRemoteDataSource(private val api: MovieService) {
    suspend fun getPopular(): Result<MovieListDto> {
        val res = api.popular()
        return if (res.isSuccessful && res.body()!=null)
            Result.success(res.body()!!)
        else
            Result.failure(Exception("TMDB error ${res.code()}"))
    }
}
