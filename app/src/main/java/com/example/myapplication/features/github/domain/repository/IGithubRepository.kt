package com.example.myapplication.features.github.domain.repository

import com.example.myapplication.features.github.domain.model.UserModel

interface IGithubRepository {
    suspend fun findByNick(value: String): Result<UserModel>
}