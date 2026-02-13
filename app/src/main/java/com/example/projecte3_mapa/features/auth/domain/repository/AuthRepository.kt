package com.example.projecte3_mapa.features.auth.domain.repository

import com.example.projecte3_mapa.features.auth.data.AuthResult
import io.github.jan.supabase.auth.user.UserSession

interface AuthRepository {
    suspend fun login(email: String, password: String): AuthResult

    suspend fun register(email: String, password: String): AuthResult

    suspend fun logout(): AuthResult

    fun currentSession(): UserSession?

    fun isLoggedIn(): Boolean
}