package com.example.myapplication.features.github.data.repository

import com.example.myapplication.features.github.data.datasource.GithubRemoteDataSource
import com.example.myapplication.features.github.domain.model.UserModel
import com.example.myapplication.features.github.domain.repository.IGithubRepository

class GithubRepository(
    val remoteDataSource: GithubRemoteDataSource
): IGithubRepository {
    override suspend fun findByNick(value: String): Result<UserModel> {
        if(value.isEmpty()) {
            return Result.failure(Exception("El campo no puede estar vacio"))
        }
        val response = remoteDataSource.getUser(value)
        response.fold(
            onSuccess = {
                    it ->
                return Result.success(UserModel(
                    nickname = it.login,
                    pathUrl = it.avatarUrl
                ))
            },
            onFailure = {
                return Result.failure(it)
            }
        )
    }
}
