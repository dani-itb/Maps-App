package com.example.projecte3_mapa.features.marker.data.remote

import com.example.projecte3_mapa.core.network.MySupabaseClient
import io.github.jan.supabase.postgrest.from

class MarkerRemoteDataSource(private val supabase: MySupabaseClient) {

    suspend fun getAllMarkers(): List<MarkerEntity> {
        return supabase.client.from("Marker").select().decodeList<MarkerEntity>()
    }

    suspend fun getMarker(id: Int): MarkerEntity {
        return supabase.client.from("Marker").select {
            filter {
                eq("id", id)
            }
        }.decodeSingle<MarkerEntity>()
    }

    suspend fun insertMarker(marker: MarkerEntity){
        supabase.client.from("Marker").insert(marker)
    }
    suspend fun updateMarker(updatedMarker: MarkerEntity){
        supabase.client.from("Marker").update({
            set("title", updatedMarker.title)
            set("coordinates", updatedMarker.coordinates)
            set("imageUrl", updatedMarker.imageUrl)
        }) { filter { eq("id", updatedMarker.id!!) } }
    }
    suspend fun deleteMarker(id: Int){
        supabase.client.from("Marker").delete{ filter { eq("id", id) } }
    }

}