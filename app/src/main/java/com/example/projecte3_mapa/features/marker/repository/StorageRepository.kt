package com.example.projecte3_mapa.features.marker.repository

import com.example.projecte3_mapa.core.network.MySupabaseClient
import io.github.jan.supabase.storage.storage
import java.util.UUID

class StorageRepository(val supabase: MySupabaseClient) {
    suspend fun uploadImage(imageFile: ByteArray): String {
        val fileName = "${System.currentTimeMillis()}_${UUID.randomUUID()}.jpg"
        val bucket = supabase.client.storage.from("images") // El nombre de tu bucket en Supabase
        bucket.upload(path = fileName, data = imageFile)
        return bucket.publicUrl(fileName)
    }

    suspend fun deleteImage(imageName: String){
        val bucket = supabase.client.storage.from("images")
        bucket.delete(imageName)
    }
}