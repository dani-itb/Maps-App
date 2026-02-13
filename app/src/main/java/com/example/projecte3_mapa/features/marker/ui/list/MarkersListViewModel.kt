package com.example.projecte3_mapa.features.marker.ui.list

import android.app.Application
import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecte3_mapa.MyApp
import com.example.projecte3_mapa.features.marker.data.remote.MarkerRemoteDataSource
import com.example.projecte3_mapa.features.marker.data.repository.MarkerRepositoryImpl
import com.example.projecte3_mapa.features.marker.domain.model.MyMarker
import com.example.projecte3_mapa.features.marker.domain.repository.MarkerRepository
import com.example.projecte3_mapa.features.marker.repository.StorageRepository
import kotlinx.coroutines.launch

class MarkersListViewModel(application: Application) : AndroidViewModel(application) {
    private val markerRepo = MarkerRepositoryImpl(MarkerRemoteDataSource(MyApp.database))
    private val storageRepo = StorageRepository(MyApp.database)


    private val _markersList = mutableStateOf<List<MyMarker>>(emptyList())
    val markersList: State<List<MyMarker>> = _markersList
    private val _markerToDelete = mutableStateOf<MyMarker?>(null)
    val markerToDelete: State<MyMarker?> = _markerToDelete

    fun getMarkers() {
        viewModelScope.launch {
            _markersList.value = markerRepo.getMarkers()
        }
    }

    fun onConfirmDeleteClicked(marker: MyMarker) {
        _markerToDelete.value = marker
    }

    fun onDismissDialog() {
        _markerToDelete.value = null
    }

    fun confirmDeletion() {
        _markerToDelete.value?.let { marker ->
            viewModelScope.launch {
                val imageName = getImageName(marker.imageUrl!!)
                storageRepo.deleteImage(imageName)
                markerRepo.deleteMarker(marker)
                _markersList.value = _markersList.value.filter { it.id != marker.id }
                _markerToDelete.value = null // Cerramos el diálogo tras borrar
            }
        }
    }

    fun getImageName(imageUrl: String): String{
        return imageUrl.substringAfterLast("/")
    }
}