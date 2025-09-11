package com.example.myapplication.features.login.data.repository

import com.example.myapplication.features.login.domain.model.LoginModel
import com.example.myapplication.features.login.domain.repository.ILoginRepository

class LoginRepository : ILoginRepository {
    override suspend fun login(email: String, password: String): Boolean {
        return email == "santiago.saavedra@ucb.edu.bo" && password == "12345"
    }
}