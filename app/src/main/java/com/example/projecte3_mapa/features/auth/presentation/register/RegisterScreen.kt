package com.example.projecte3_mapa.features.auth.presentation.register

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projecte3_mapa.features.auth.data.AuthResult

@Composable
fun RegisterScreen(onRegisterSuccess: () -> Unit) {
    val context = LocalContext.current
    val viewModel: RegisterViewModel = viewModel()

    val isLoggedIn by viewModel.isLoggedIn
    val authResult by viewModel.authResult
    val showError by viewModel.showError


    if (isLoggedIn) {
        onRegisterSuccess()
    } else {
        if (showError) {
            val errorMessage = (authResult as AuthResult.Error).message
            if (errorMessage.contains("weak_password")) {
                Toast.makeText(
                    context,
                    "Password should be at least 6 characters",
                    Toast.LENGTH_LONG
                ).show()
            } else {
                Toast.makeText(context, "An error has ocurred", Toast.LENGTH_LONG).show()
            }
            viewModel.errorMessageShowed()
        }
        RegisterForm(viewModel)
    }
}

@Composable
fun RegisterForm(viewModel: RegisterViewModel) {
    val email by viewModel.email
    val password by viewModel.password
    Column(
        Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(value = email, onValueChange = { viewModel.editEmail(it) }, label = { Text("Email") })
        TextField(value = password, onValueChange = { viewModel.editPassword(it) }, label = { Text("Password") })
        Button(onClick = { viewModel.signUp() }) {
            Text("Register")
        }
    }
}