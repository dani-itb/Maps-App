package com.example.projecte3_mapa.features.map.ui


import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projecte3_mapa.core.permissions.AppPermission
import com.example.projecte3_mapa.core.permissions.PermissionContent
import com.example.projecte3_mapa.core.permissions.PermissionStatus
import com.example.projecte3_mapa.core.permissions.rememberPermissionManager

@Composable
fun MapScreen(viewModel: MapViewModel = viewModel()) {
    val permissionManager =
        rememberPermissionManager(AppPermission.Location)

    val uiState by viewModel.uiState

    LaunchedEffect(permissionManager.status) {
        if (permissionManager.status == PermissionStatus.Unknown) {
            permissionManager.requestPermissions()
        }
        viewModel.onPermissionResult(permissionManager.status)
    }

    when (uiState) {
        MapPermissionState.NavigateToMap ->
            MapView(viewModel, modifier = Modifier)

        MapPermissionState.ShowDenied ->
            PermissionContent(
                PermissionStatus.Denied,
                permissionManager.requestPermissions
            )

        MapPermissionState.ShowPermanentlyDenied ->
            PermissionContent(
                PermissionStatus.PermanentlyDenied,
                {}
            )

        MapPermissionState.Requesting ->
            PermissionContent(
                PermissionStatus.Unknown,
                permissionManager.requestPermissions
            )
    }
}
