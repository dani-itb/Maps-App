package com.example.projecte3_mapa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.projecte3_mapa.core.navigation.AppNavHost
import com.example.projecte3_mapa.core.theme.Projecte3MapaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Projecte3MapaTheme {
                AppNavHost()
            }
        }
    }
}