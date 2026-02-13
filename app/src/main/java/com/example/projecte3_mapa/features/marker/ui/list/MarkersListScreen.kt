package com.example.projecte3_mapa.features.marker.ui.list

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxState
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.projecte3_mapa.features.marker.domain.model.MyMarker

@Composable
fun MarkersListScreen(
    viewModel: MarkersListViewModel = viewModel(),
    navigateToDetail: (Int) -> Unit
) {
    val markers by viewModel.markersList
    val markerToDelete by viewModel.markerToDelete
    LaunchedEffect(Unit) {
        viewModel.getMarkers()
    }
    markerToDelete?.let { marker ->
        AlertDialog(
            onDismissRequest = { viewModel.onDismissDialog() },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.confirmDeletion()
                }) { Text("Eliminar", color = Color.Red) }
            },
            dismissButton = {
                TextButton(onClick = { viewModel.onDismissDialog() }) { Text("Cancelar") }
            },
            title = { Text("¿Eliminar marcador?") },
            text = { Text("Esta acción no se puede deshacer.") }
        )
    }
    Column(Modifier.fillMaxSize()) {
        LazyColumn(Modifier.fillMaxSize()) {
            items(markers, key = { it.id!! }) { marker ->
                val dismissState = rememberSwipeToDismissBoxState(
                    confirmValueChange = { value ->
                        if (value == SwipeToDismissBoxValue.EndToStart) {
                            viewModel.onConfirmDeleteClicked(marker)
                            false // Retornamos false para que el item no desaparezca hasta confirmar
                        } else false
                    }
                )

                SwipeToDismissBox(
                    state = dismissState,
                    backgroundContent = { DismissBackground(dismissState) },
                    enableDismissFromStartToEnd = false, // Solo borrar deslizando a la izquierda
                    content = {
                        MarkerItem(marker, navigateToDetail)
                    }
                )
            }
        }
    }
}

@Composable
fun MarkerItem(marker: MyMarker, navigateToDetail: (Int) -> Unit) {
    Card(
        border = BorderStroke(2.dp, Color.LightGray),
        modifier = Modifier.fillMaxWidth(),
        onClick = { navigateToDetail(marker.id!!) }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column {
                Text(marker.title, fontSize = 28.sp, fontWeight = FontWeight.Bold)
                Text(text = "Coordinates: ${marker.coordinates}")
            }
        }
    }
}

@Composable
fun DismissBackground(dismissState: SwipeToDismissBoxState) {
    val color = when (dismissState.dismissDirection) {
        SwipeToDismissBoxValue.EndToStart -> Color.Red.copy(alpha = 0.8f)
        else -> Color.Transparent
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color)
            .padding(horizontal = 20.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        Icon(
            Icons.Default.Delete,
            contentDescription = "Borrar",
            tint = Color.White
        )
    }
}