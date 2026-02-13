package com.example.projecte3_mapa.features.auth.repository

import com.example.projecte3_mapa.core.network.MySupabaseClient
import com.example.projecte3_mapa.features.auth.data.AuthResult
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.user.UserSession

class AuthRepository(val supabase: MySupabaseClient) {

    suspend fun login(email: String, password: String): AuthResult {
        return try {
            supabase.client.auth.signInWith(Email) {
                this.email = email
                this.password = password
            }
            AuthResult.Success
        } catch (e: Exception) {
            AuthResult.Error(e.message ?: "Error al iniciar sesión")
        }
    }

    suspend fun register(email: String, password: String): AuthResult {
        return try {
            supabase.client.auth.signUpWith(Email) {
                this.email = email
                this.password = password
            }
            AuthResult.Success
        } catch (e: Exception) {
            AuthResult.Error(e.message ?: "Error al registrarse")
        }
    }

    suspend fun logout(): AuthResult {
        return try {
            supabase.client.auth.signOut()
            AuthResult.Success
        } catch (e: Exception) {
            AuthResult.Error(e.message ?: "Error al cerrar sesión")
        }
    }

    fun currentSession(): UserSession? {
        return supabase.client.auth.currentSessionOrNull()
    }

    fun isLoggedIn(): Boolean {
        return supabase.client.auth.currentSessionOrNull() != null
    }

}