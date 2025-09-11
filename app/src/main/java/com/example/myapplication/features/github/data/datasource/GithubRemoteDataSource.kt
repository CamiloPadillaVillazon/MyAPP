package com.example.myapplication.features.github.data.datasource

import com.example.myapplication.features.github.data.api.dto.GithubDto
import com.example.myapplication.features.github.data.api.GithubService

class GithubRemoteDataSource (
    val githubService: GithubService
){
    suspend fun getUser(nick: String) : Result<GithubDto> {
        val response = githubService.getInfoAvatar(nick)
        return if (response.isSuccessful) {
            Result.success(response.body()!!)
        } else{
            Result.failure(Exception("Error al obtener el usuario"))
        }
    }
}