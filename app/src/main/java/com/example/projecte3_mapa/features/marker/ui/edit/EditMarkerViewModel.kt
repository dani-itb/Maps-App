package com.example.projecte3_mapa.features.marker.ui.edit

import android.app.Application
import android.net.Uri
import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecte3_mapa.MyApp
import com.example.projecte3_mapa.features.marker.domain.repository.MarkerRepository
import com.example.projecte3_mapa.features.marker.repository.StorageRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.toRoute
import com.example.projecte3_mapa.core.navigation.Destination
import com.example.projecte3_mapa.core.permissions.PermissionStatus
import com.example.projecte3_mapa.features.marker.data.remote.MarkerRemoteDataSource
import com.example.projecte3_mapa.features.marker.data.repository.MarkerRepositoryImpl
import com.example.projecte3_mapa.features.marker.ui.create.CreateMarkerPermissionState


class EditMarkerViewModel(application: Application, savedStateHandle: SavedStateHandle) :
    AndroidViewModel(application) {
    private val markerRepo = MarkerRepositoryImpl(MarkerRemoteDataSource(MyApp.database))
    private val storageRepo = StorageRepository(MyApp.database)

    private val editMarkerRoute = savedStateHandle.toRoute<Destination.EditMarker>()
    val markerId: Int = editMarkerRoute.markerId

    var markerName by mutableStateOf("")
        private set

    var currentRemoteImageUrl by mutableStateOf<String?>(null)
        private set

    var newLocalImageUri by mutableStateOf<Uri?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    var showDialog by mutableStateOf(false)

    var tempCameraUri: Uri? = null

    init {
        loadMarkerData()
    }

    private fun loadMarkerData() {
        viewModelScope.launch {
            val marker = markerRepo.getMarkerById(markerId)
            marker.let {
                markerName = it.title
                currentRemoteImageUrl = it.imageUrl // La URL de Supabase
                // No tocamos newLocalImageUri, se queda en null
            }
        }
    }

    fun onNameChange(text: String) {
        markerName = text
    }

    fun onNewImageSelected(uri: Uri?) {
        newLocalImageUri = uri
    }

    fun onCameraImageSaved() {
        newLocalImageUri = tempCameraUri
    }

    fun updateMarker(onSuccess: () -> Unit) {
        if (markerName.isBlank()) return

        viewModelScope.launch(Dispatchers.IO) {
            try {
                isLoading = true

                // 1. Determinar qué imagen usar
                val finalImageUrl: String? = if (newLocalImageUri != null) {
                    // CASO A: El usuario eligió una foto nueva -> Subir a Supabase
                    uploadNewImage(newLocalImageUri!!)
                } else {
                    // CASO B: No tocó la foto -> Mantener la que ya tenía
                    currentRemoteImageUrl
                }

                // 2. Crear objeto actualizado
                // Nota: Asumo que tienes el objeto completo o recuperas la location vieja
                val originalMarker = markerRepo.getMarkerById(markerId)

                val updatedMarker = originalMarker.copy(
                    title = markerName,
                    imageUrl = finalImageUrl
                )

                // 3. Actualizar en Room (Base de datos local)
                markerRepo.updateMarker(updatedMarker)

                withContext(Dispatchers.Main) {
                    isLoading = false
                    onSuccess()
                }
            } catch (e: Exception) {
                Log.e("EditMarker", "Error actualizando", e)
                withContext(Dispatchers.Main) { isLoading = false }
            }
        }
    }

    private suspend fun uploadNewImage(uri: Uri): String? {
        val contentResolver = getApplication<Application>().contentResolver
        val bytes = contentResolver.openInputStream(uri)?.use { it.readBytes() } ?: return null
        return storageRepo.uploadImage(bytes) // Tu función de subida a Supabase
    }

    private val _uiState =
        mutableStateOf<CreateMarkerPermissionState>(CreateMarkerPermissionState.Requesting)
    val uiState: MutableState<CreateMarkerPermissionState> = _uiState

    fun onPermissionResult(status: PermissionStatus) {
        _uiState.value = when (status) {
            PermissionStatus.Granted ->
                CreateMarkerPermissionState.NavigateToCreateMarker

            PermissionStatus.Denied ->
                CreateMarkerPermissionState.ShowDenied

            PermissionStatus.PermanentlyDenied ->
                CreateMarkerPermissionState.ShowPermanentlyDenied

            PermissionStatus.Unknown ->
                CreateMarkerPermissionState.Requesting
        }
    }
}