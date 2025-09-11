package com.example.myapplication.features.login.domain.usecase

import com.example.myapplication.features.login.domain.model.LoginModel
import com.example.myapplication.features.login.domain.repository.ILoginRepository

class LoginWithCredentialsUseCase(
    private val repo: ILoginRepository
) {
    suspend operator fun invoke(email: String, password: String): Boolean {
        return repo.login(email, password)
    }
}