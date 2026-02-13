package com.example.projecte3_mapa.features.map.ui

import android.app.Application
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.projecte3_mapa.core.location.LocationProvider
import com.example.projecte3_mapa.core.permissions.PermissionStatus
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.launch

//Heredo de la clase AndroidViewModel para poder usar el contexto de la aplicación
class MapViewModel(application: Application): AndroidViewModel(application) {

    val locationProvider = LocationProvider(application)

    private val _uiState =
        mutableStateOf<MapPermissionState>(MapPermissionState.Requesting)
    val uiState: State<MapPermissionState> = _uiState

    private val _userLocation = mutableStateOf<LatLng?>(null)
    val userLocation: State<LatLng?> = _userLocation

    fun obtenerUbicacionActual() {
        viewModelScope.launch {
            val location = locationProvider.getCurrentLocation()
            if (location != null) {
                _userLocation.value = LatLng(location.latitude, location.longitude)
            }
        }
    }

    fun onPermissionResult(status: PermissionStatus) {
        _uiState.value = when (status) {
            PermissionStatus.Granted -> MapPermissionState.NavigateToMap
            PermissionStatus.Denied -> MapPermissionState.ShowDenied
            PermissionStatus.PermanentlyDenied -> MapPermissionState.ShowPermanentlyDenied
            PermissionStatus.Unknown -> MapPermissionState.Requesting
        }
    }


}