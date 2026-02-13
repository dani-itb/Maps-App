package com.example.projecte3_mapa.core.navigation

import kotlinx.serialization.Serializable

sealed class Destination() {

    @Serializable
    object Login: Destination()

    @Serializable
    object Register: Destination()

    @Serializable
    object MapScreen: Destination()

    @Serializable
    object MarkersList: Destination()

    @Serializable
    object Marker: Destination()

    @Serializable
    data class EditMarker(val markerId: Int): Destination()

    @Serializable
    object Logout: Destination()
}