package com.example.projecte3_mapa.features.auth.presentation.login

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projecte3_mapa.features.auth.data.AuthResult

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit, navigateToRegister: () -> Unit) {
    val context = LocalContext.current
    val viewModel: LoginViewModel = viewModel()
    val isLoggedIn by viewModel.isLoggedIn
    val authResult by viewModel.authResult
    val showError by viewModel.showError
    viewModel.checkExistingSession()
    LaunchedEffect(isLoggedIn) {
        Log.d("LOGIN SCREEN", "$isLoggedIn")
        if (isLoggedIn) {
            onLoginSuccess()
        }
    }
    if (showError) {
        val errorMessage = (authResult as AuthResult.Error).message
        if (errorMessage.contains("invalid_credentials")) {
            Toast.makeText(context, "Invalid credentials", Toast.LENGTH_LONG).show()
        } else {
            Toast.makeText(context, "An error has ocurred", Toast.LENGTH_LONG).show()
        }
        viewModel.errorMessageShowed()
    }
    LoginForm(viewModel, navigateToRegister)
}

@Composable
fun LoginForm(viewModel: LoginViewModel, navigateToRegister: () -> Unit) {
    val email by viewModel.email
    val password by viewModel.password
    Column(
        Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            value = email,
            onValueChange = { viewModel.editEmail(it) },
            label = { Text("Email") })
        TextField(
            value = password,
            onValueChange = { viewModel.editPassword(it) },
            label = { Text("Password") })
        Button(onClick = { viewModel.signIn() }) {
            Text("Login")
        }
        Button(onClick = navigateToRegister) {
            Text("Register here")
        }
    }
}