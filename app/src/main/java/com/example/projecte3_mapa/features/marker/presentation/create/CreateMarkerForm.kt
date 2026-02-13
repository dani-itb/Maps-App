package com.example.projecte3_mapa.features.marker.presentation.create

import android.net.Uri
import android.util.Log
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.projecte3_mapa.core.utils.FileUtils
import com.google.android.gms.maps.model.LatLng

@Composable
fun CreateMarkerForm(
    viewModel: CreateMarkerViewModel,
    markerLocation: LatLng?,
    navigateToMap: () -> Unit
) {
    val context = LocalContext.current
    val markerName by viewModel.markerName
    val userLocation by viewModel.userLocation
    val imageUri by viewModel.imageUri
    val showDialog by viewModel.showDialog
    val isLoading by viewModel.isLoading
    val creationSuccess by viewModel.creationSuccess

    if (creationSuccess) {
        navigateToMap()
    }

    val takePictureLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) {
                viewModel.onCameraImageSaved()
            }
        }

    val pickImageLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                viewModel.setImageUri(it)
            }
        }

    if (markerLocation == null) {
        viewModel.getUserLocation()
    }

    Column(
        Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TextField(
            placeholder = { Text("Marker title") },
            value = markerName,
            onValueChange = { viewModel.editMarkerName(it) }
        )
        if (showDialog) {
            AlertDialog(
                onDismissRequest = { viewModel.changeShowDialog(false) },
                title = { Text("Selecciona una opción") },
                text = { Text("¿Quieres tomar una foto o elegir una desde la galería?") },
                confirmButton = {
                    TextButton(onClick = {
                        viewModel.changeShowDialog(false)
                        val uri = FileUtils.createImageUri(context)
                        uri?.let {
                            viewModel.tempUri = it
                            takePictureLauncher.launch(it)
                        }
                    }) { Text("Tomar Foto") }
                },
                dismissButton = {
                    TextButton(onClick = {
                        viewModel.changeShowDialog(false)
                        pickImageLauncher.launch("image/*")
                    }) { Text("Elegir de Galería") }
                }
            )
        }

        Button(onClick = { viewModel.changeShowDialog(true) }) {
            Text("Abrir Cámara o Galería")
        }
        Spacer(modifier = Modifier.height(24.dp))
        imageUri?.let {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(imageUri)
                    .crossfade(true)
                    .build(),
                contentDescription = null,
                modifier = Modifier
                    .size(300.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop,
                onError = {
                    Log.e("COIL", "Error cargando imagen", it.result.throwable)
                }
            )
        }

        if (isLoading) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = {
                    if (markerLocation != null || userLocation != null) {
                        viewModel.createMarker(markerName, markerLocation ?: userLocation)
                    }
                },
                enabled = !isLoading
            ) {
                Text("Add marker")
            }
        }
    }
}