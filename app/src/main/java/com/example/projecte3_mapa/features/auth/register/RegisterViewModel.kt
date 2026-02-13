package com.example.projecte3_mapa.features.auth.register

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecte3_mapa.MyApp
import com.example.projecte3_mapa.features.auth.data.AuthResult
import com.example.projecte3_mapa.features.auth.repository.AuthRepository
import kotlinx.coroutines.launch

class RegisterViewModel(): ViewModel() {
    private val authRepo = AuthRepository(MyApp.database)
    private val _email = mutableStateOf<String>("")
    val email: State<String> = _email
    private val _password = mutableStateOf<String>("")
    val password: State<String> = _password
    private val _showError = mutableStateOf<Boolean>(false)
    val showError: State<Boolean> = _showError
    private val _isLoggedIn = mutableStateOf(false)
    val isLoggedIn: State<Boolean> = _isLoggedIn
    private val _authResult = mutableStateOf<AuthResult>(AuthResult.Success)
    val authResult: State<AuthResult> = _authResult

    fun editEmail(value: String) {
        _email.value = value
    }

    fun editPassword(value: String) {
        _password.value = value
    }

    fun signUp() {
        viewModelScope.launch {
            _authResult.value = authRepo.register(_email.value, _password.value)
            if (_authResult.value is AuthResult.Error) {
                _showError.value = true
            }
            else{
                _isLoggedIn.value = true
            }
        }
    }

    fun errorMessageShowed(){
        _showError.value = false
    }


}