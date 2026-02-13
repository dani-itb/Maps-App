package com.example.projecte3_mapa.core.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AddBox
import androidx.compose.material.icons.filled.Dehaze
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Map
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.projecte3_mapa.core.navigation.Destination

enum class DrawerItem(
    val icon: ImageVector,
    val text: String,
    val destination: Destination
) {
    Map(Icons.Default.Map, "Mapa", Destination.MapScreen),
    Marker(Icons.Default.Dehaze, "Lista de marcadores", Destination.MarkersList),
    MarkersList(Icons.Default.AddBox, "Crear marcador", Destination.Marker),
    Logout(Icons.AutoMirrored.Filled.Logout, "Logout", Destination.Logout)
}