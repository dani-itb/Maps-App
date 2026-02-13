package com.example.projecte3_mapa.features.auth.domain.usecase

import com.example.projecte3_mapa.MyApp
import com.example.projecte3_mapa.features.auth.data.repository.AuthRepositoryImpl

class RegisterUseCase {
    private val repository = AuthRepositoryImpl(MyApp.database)
    suspend fun register(email: String, password: String) = repository.register(email, password)

}