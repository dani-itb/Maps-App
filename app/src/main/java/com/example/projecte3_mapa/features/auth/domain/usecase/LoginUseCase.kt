package com.example.projecte3_mapa.features.auth.domain.usecase

import com.example.projecte3_mapa.MyApp
import com.example.projecte3_mapa.features.auth.data.repository.AuthRepositoryImpl

class LoginUseCase() {
    private val repository = AuthRepositoryImpl(MyApp.database)
    suspend fun login(email: String, password: String) = repository.login(email, password)
    fun isLoggedIn() = repository.isLoggedIn()
}