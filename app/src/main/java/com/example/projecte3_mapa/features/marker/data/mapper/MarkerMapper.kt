package com.example.projecte3_mapa.features.marker.data.mapper

import com.example.projecte3_mapa.features.marker.data.remote.MarkerEntity
import com.example.projecte3_mapa.features.marker.domain.model.MyMarker
import com.google.android.gms.maps.model.LatLng

fun MarkerEntity.toDomain(): MyMarker =
    MyMarker(
        id = id,
        title = title,
        coordinates = coordinates.toLatLng(),
        imageUrl = imageUrl
    )

fun MyMarker.toEntity(): MarkerEntity =
    MarkerEntity(
        id = id,
        title = title,
        coordinates = "${coordinates.latitude}, ${coordinates.longitude}",
        imageUrl = imageUrl
    )

private fun String.toLatLng(): LatLng {
    val coordinates = LatLng(split(", ")[0].toDouble(), split(",")[1].toDouble())
    return coordinates
}