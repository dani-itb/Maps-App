package com.example.projecte3_mapa.features.auth.logout

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecte3_mapa.MyApp
import com.example.projecte3_mapa.features.auth.data.AuthResult
import com.example.projecte3_mapa.features.auth.repository.AuthRepository
import kotlinx.coroutines.launch

class LogoutViewModel(): ViewModel() {
    private val authRepo = AuthRepository(MyApp.database)
    private val _loggedOut = mutableStateOf<Boolean>(false)
    val loggedOut: State<Boolean> = _loggedOut
    private val _showError = mutableStateOf<Boolean>(false)
    val showError: State<Boolean> = _showError
    private val _authResult = mutableStateOf<AuthResult>(AuthResult.Success)
    val authResult: State<AuthResult> = _authResult

    init {
        logout()
    }

    fun logout() {
        viewModelScope.launch {
            val authResult = authRepo.logout()
            if(authResult is AuthResult.Success){
                _loggedOut.value = true
            }
            else{
                _showError.value = true
            }
        }
    }

    fun errorMessageShowed(){
        _showError.value = false
    }
}