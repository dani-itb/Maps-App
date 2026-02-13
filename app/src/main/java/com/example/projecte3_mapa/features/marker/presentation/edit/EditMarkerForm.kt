package com.example.projecte3_mapa.features.marker.presentation.edit

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.projecte3_mapa.core.utils.FileUtils

@Composable
fun EditMarkerForm(
    viewModel: EditMarkerViewModel,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current

    // Launches para cámara y galería
    val takePictureLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) viewModel.onCameraImageSaved()
    }

    val pickImageLauncher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let { viewModel.onNewImageSelected(it) }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // --- SECCIÓN DE IMAGEN ---
        Box(
            modifier = Modifier
                .size(200.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.Gray)
                .clickable { viewModel.showDialog = true }, // Al hacer click abre el diálogo
            contentAlignment = Alignment.Center
        ) {
            // LÓGICA DE VISUALIZACIÓN
            val imageModel = viewModel.newLocalImageUri ?: viewModel.currentRemoteImageUrl

            if (imageModel != null) {
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(imageModel)
                        .crossfade(true)
                        .build(),
                    contentDescription = "Imagen del marcador",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            } else {
                Icon(Icons.Default.AddAPhoto, contentDescription = null, tint = Color.White)
            }

            // Icono de "editar" superpuesto
            Icon(
                imageVector = Icons.Default.Edit,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
                    .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                    .padding(4.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- FORMULARIO ---
        OutlinedTextField(
            value = viewModel.markerName,
            onValueChange = { viewModel.onNameChange(it) },
            label = { Text("Nombre del lugar") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- BOTÓN GUARDAR ---
        if (viewModel.isLoading) {
            CircularProgressIndicator()
        } else {
            Button(
                onClick = {
                    viewModel.updateMarker {
                        onNavigateBack() // Volver al mapa cuando termine
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Cambios")
            }
        }
    }


    // --- DIÁLOGO DE SELECCIÓN (Igual que en tu código original) ---
    if (viewModel.showDialog) {
        AlertDialog(
            onDismissRequest = { viewModel.showDialog = false },
            title = { Text("Cambiar imagen") },
            text = { Text("Elige una nueva foto") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.showDialog = false
                    val uri = FileUtils.createImageUri(context)
                    uri?.let {
                        viewModel.tempCameraUri = it
                        takePictureLauncher.launch(it)
                    }
                }) { Text("Cámara") }
            },
            dismissButton = {
                TextButton(onClick = {
                    viewModel.showDialog = false
                    pickImageLauncher.launch("image/*")
                }) { Text("Galería") }
            }
        )
    }
}