package com.example.projecte3_mapa.features.marker.ui.create

sealed class CreateMarkerPermissionState {
    object Requesting : CreateMarkerPermissionState()
    object ShowDenied : CreateMarkerPermissionState()
    object ShowPermanentlyDenied : CreateMarkerPermissionState()
    object NavigateToCreateMarker : CreateMarkerPermissionState()
}
