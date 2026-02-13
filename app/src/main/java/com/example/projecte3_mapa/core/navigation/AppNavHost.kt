package com.example.projecte3_mapa.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.projecte3_mapa.features.map.ui.MapScreen
import com.example.projecte3_mapa.features.marker.presentation.create.CreateMarkerScreen
import com.example.projecte3_mapa.core.layout.MainScaffold
import com.example.projecte3_mapa.features.auth.presentation.login.LoginScreen
import com.example.projecte3_mapa.features.auth.presentation.logout.LogoutScreen
import com.example.projecte3_mapa.features.auth.presentation.register.RegisterScreen
import com.example.projecte3_mapa.features.marker.presentation.edit.EditMarkerScreen
import com.example.projecte3_mapa.features.marker.presentation.list.MarkersListScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Destination.Login
    ) {
        composable<Destination.Login> {
            LoginScreen(
                { navController.navigate(Destination.MapScreen) },
                { navController.navigate(Destination.Register) }
            )
        }
        composable<Destination.Register> { RegisterScreen { navController.navigate(Destination.MapScreen) } }
        composable<Destination.MapScreen> { MainScaffold(navController) { MapScreen() } }
        composable<Destination.MarkersList> {
            MainScaffold(navController) {
                MarkersListScreen {
                    navController.navigate(
                        Destination.EditMarker(it)
                    )
                }
            }
        }
        composable<Destination.Marker> {
            MainScaffold(navController) {
                CreateMarkerScreen {
                    navController.navigate(Destination.MapScreen) {
                        popUpTo(Destination.MapScreen) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            }
        }
        composable<Destination.EditMarker> {
            MainScaffold(navController) {
                EditMarkerScreen {
                    navController.navigate(Destination.MarkersList) {
                        popUpTo(Destination.MarkersList) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            }
        }
        composable<Destination.Logout> {
            LogoutScreen {
                navController.navigate(Destination.Login) {
                    popUpTo(Destination.Login) { inclusive = false }
                    launchSingleTop = true
                }
            }
        }
    }
}