package com.example.projecte3_mapa.features.marker.ui.create

import android.app.Application
import android.net.Uri
import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecte3_mapa.MyApp
import com.example.projecte3_mapa.core.location.LocationProvider
import com.example.projecte3_mapa.core.permissions.PermissionStatus
import com.example.projecte3_mapa.features.marker.data.remote.MarkerRemoteDataSource
import com.example.projecte3_mapa.features.marker.data.repository.MarkerRepositoryImpl
import com.example.projecte3_mapa.features.marker.domain.model.MyMarker
import com.example.projecte3_mapa.features.marker.domain.repository.MarkerRepository
import com.example.projecte3_mapa.features.marker.repository.StorageRepository
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class CreateMarkerViewModel(application: Application) : AndroidViewModel(application) {
    private val markerRepo = MarkerRepositoryImpl(MarkerRemoteDataSource(MyApp.database))
    val storageRepo = StorageRepository(MyApp.database)

    private val _markerName = mutableStateOf<String>("")
    val markerName: State<String> = _markerName
    private val _userLocation = mutableStateOf<LatLng?>(null)
    val userLocation: State<LatLng?> = _userLocation
    private var _imageUri = mutableStateOf<Uri?>(null)
    val imageUri: State<Uri?> = _imageUri
    private var _showDialog = mutableStateOf(false)
    val showDialog: State<Boolean> = _showDialog
    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading
    private val _creationSuccess = mutableStateOf(false)
    val creationSuccess: State<Boolean> = _creationSuccess

    var tempUri: Uri? = null
    fun onCameraImageSaved() {
        _imageUri.value = tempUri
    }

    fun setImageUri(uri: Uri?) {
        _imageUri.value = uri
    }

    fun changeShowDialog(value: Boolean) {
        _showDialog.value = value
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

    fun editMarkerName(newMarkerName: String) {
        _markerName.value = newMarkerName
    }

    fun createMarker(markerName: String, markerLocation: LatLng?) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                var remoteImageUrl: String? = null
                imageUri.value?.let { uri ->
                    val contentResolver = getApplication<Application>().contentResolver
                    val bytes = contentResolver.openInputStream(uri)?.use {
                        it.readBytes()
                    }
                    if (bytes != null) {
                        remoteImageUrl = storageRepo.uploadImage(bytes)
                        Log.d("Supabase", "Imagen subida: $remoteImageUrl")
                    }
                }
                val marker = MyMarker(null, markerName, markerLocation!!, remoteImageUrl)
                markerRepo.insertMarker(marker)
                withContext(Dispatchers.Main) {
                    _isLoading.value = false
                    _creationSuccess.value = true
                }
            } catch (e: Exception) {
                Log.e("CreateMarker", "Error subiendo imagen o guardando", e)
                withContext(Dispatchers.Main) {
                    _isLoading.value = false
                }
            }
        }
    }

    fun getUserLocation() {
        viewModelScope.launch {
            val location = LocationProvider(getApplication()).getCurrentLocation()
            _userLocation.value = LatLng(location!!.latitude, location.longitude)
        }
    }
}