package com.example.projecte3_mapa.features.marker.presentation.create

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projecte3_mapa.core.permissions.AppPermission
import com.example.projecte3_mapa.core.permissions.PermissionContent
import com.example.projecte3_mapa.core.permissions.PermissionStatus
import com.example.projecte3_mapa.core.permissions.rememberPermissionManager

@Composable
fun CreateMarkerScreen(
    viewModel: CreateMarkerViewModel = viewModel(), navigateToMap: () -> Unit
) {
    val permissionManager =
        rememberPermissionManager(AppPermission.CameraAndAudio)

    val uiState by viewModel.uiState

    LaunchedEffect(permissionManager.status) {
        if (permissionManager.status == PermissionStatus.Unknown) {
            permissionManager.requestPermissions()
        }
        viewModel.onPermissionResult(permissionManager.status)
    }

    when (uiState) {
        CreateMarkerPermissionState.NavigateToCreateMarker ->
            CreateMarkerForm(viewModel, null, navigateToMap)

        CreateMarkerPermissionState.ShowDenied ->
            PermissionContent(
                PermissionStatus.Denied,
                permissionManager.requestPermissions
            )

        CreateMarkerPermissionState.ShowPermanentlyDenied ->
            PermissionContent(
                PermissionStatus.PermanentlyDenied,
                {}
            )

        CreateMarkerPermissionState.Requesting ->
            PermissionContent(
                PermissionStatus.Unknown,
                permissionManager.requestPermissions
            )
    }
}