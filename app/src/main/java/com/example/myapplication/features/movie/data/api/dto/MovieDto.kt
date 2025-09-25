package com.example.myapplication.features.movie.data.api.dto

import com.google.gson.annotations.SerializedName


data class MovieDto(
    val id: Int,
    val title: String,
    @SerializedName("poster_path") val posterPath: String?
)

