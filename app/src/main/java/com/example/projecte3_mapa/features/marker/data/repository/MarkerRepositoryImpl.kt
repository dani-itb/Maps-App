package com.example.projecte3_mapa.features.marker.data.repository

import com.example.projecte3_mapa.features.marker.data.remote.MarkerRemoteDataSource
import com.example.projecte3_mapa.features.marker.data.mapper.toDomain
import com.example.projecte3_mapa.features.marker.data.mapper.toEntity
import com.example.projecte3_mapa.features.marker.domain.model.MyMarker
import com.example.projecte3_mapa.features.marker.domain.repository.MarkerRepository

class MarkerRepositoryImpl(val remoteDataSource: MarkerRemoteDataSource): MarkerRepository {
    override suspend fun insertMarker(marker: MyMarker) {
        remoteDataSource.insertMarker(marker.toEntity())
    }

    override suspend fun getMarkers(): List<MyMarker> {
        val markersList = remoteDataSource.getAllMarkers()
        return markersList.map { it.toDomain() }
    }

    override suspend fun getMarkerById(markerId: Int): MyMarker {
        val marker = remoteDataSource.getMarker(markerId)
        return marker.toDomain()
    }

    override suspend fun updateMarker(updatedMarker: MyMarker) {
        val markerEntity = updatedMarker.toEntity()
        remoteDataSource.updateMarker(markerEntity)
    }

    override suspend fun deleteMarker(deletedMarker: MyMarker) {
        remoteDataSource.deleteMarker(deletedMarker.id!!)
    }
}