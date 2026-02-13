package com.example.projecte3_mapa.features.marker.domain.model

import com.google.android.gms.maps.model.LatLng

data class MyMarker(
    val id: Int?,
    val title: String,
    val coordinates: LatLng,
    val imageUrl: String?
)