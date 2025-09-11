package com.example.myapplication.features.login.domain.repository

import com.example.myapplication.features.login.domain.model.LoginModel

interface ILoginRepository {
    suspend fun login(email: String, password: String): Boolean
}