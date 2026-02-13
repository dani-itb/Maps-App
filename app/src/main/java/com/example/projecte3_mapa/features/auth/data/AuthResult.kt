package com.example.projecte3_mapa.features.auth.data

sealed class AuthResult {
    object Success : AuthResult()
    data class Error(val message: String) : AuthResult()
}