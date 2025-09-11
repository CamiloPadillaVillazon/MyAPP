package com.example.myapplication.features.github.domain.usecase

import com.example.myapplication.features.github.domain.model.UserModel
import com.example.myapplication.features.github.domain.repository.IGithubRepository
import kotlinx.coroutines.delay

class FindByNickNameUseCase(private val repo: IGithubRepository) {
    suspend operator fun invoke(nickname: String): Result<UserModel> {
        delay(2000)
        return repo.findByNick(nickname)
    }
}