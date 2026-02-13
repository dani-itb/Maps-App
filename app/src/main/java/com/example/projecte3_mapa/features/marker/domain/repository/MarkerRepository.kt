package com.example.projecte3_mapa.features.marker.domain.repository

import com.example.projecte3_mapa.features.marker.domain.model.MyMarker

interface MarkerRepository {

    suspend fun insertMarker(marker: MyMarker)

    suspend fun getMarkers(): List<MyMarker>

    suspend fun getMarkerById(markerId: Int): MyMarker

    suspend fun updateMarker(updatedMarker: MyMarker)

    suspend fun deleteMarker(deletedMarker: MyMarker)
}