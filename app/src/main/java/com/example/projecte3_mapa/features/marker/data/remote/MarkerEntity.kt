package com.example.projecte3_mapa.features.marker.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class MarkerEntity(
    val id: Int? = null,
    val title: String,
    val coordinates: String,
    val imageUrl: String?
)