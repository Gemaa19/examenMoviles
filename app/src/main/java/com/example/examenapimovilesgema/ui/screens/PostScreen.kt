package com.example.examenapimovilesgema.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp

import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import com.example.examenapimovilesgema.data.model.Product
import com.example.examenapimovilesgema.presentation.viewmodel.PostViewModel
import com.example.examenapimovilesgema.presentation.viewmodel.UiState

@Composable
fun PostScreen(vm: PostViewModel) {
    when (val state = vm.state) {

        UiState.Loading -> Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }

        is UiState.Error -> Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Error: ${state.msg}")
                Spacer(Modifier.height(12.dp))
                Button(onClick = { vm.loadProducts() }) {
                    Text("Reintentar")
                }
            }
        }

        is UiState.Success -> LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(state.data, key = { it._id }) { producto ->
                ProductCard(producto)
            }
        }
    }
}

@Composable
private fun ProductCard(c: Product) {

    // CAMBIO 1: Usamos directamente c.image. No hace falta buildImageUrl.
    // Si tu modelo usa 'image' asegúrate de llamarlo así.
    val painter = rememberAsyncImagePainter(model = c.image)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp) // Un poco de margen lateral
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            // Imagen con estados
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color.LightGray),
                contentAlignment = Alignment.Center
            ) {
                // Indicador de carga y error (esto estaba bien)
                when (painter.state) {
                    is AsyncImagePainter.State.Loading -> {
                        CircularProgressIndicator(strokeWidth = 2.dp)
                    }
                    is AsyncImagePainter.State.Error -> {
                        // Opcional: poner un icono de error aquí
                        Text("Error", style = MaterialTheme.typography.labelSmall)
                    }
                    else -> Unit
                }

                // CAMBIO 2: ¡He descomentado esto! Es lo que pinta la foto.
                Image(
                    painter = painter,
                    contentDescription = c.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(Modifier.width(12.dp))

            // Texto
            Column(Modifier.weight(1f)) {
                Text(
                    text = c.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(Modifier.height(4.dp))
                // CAMBIO 3: Asegúrate de mostrar el precio, es más relevante que la descripción a veces
                Text(
                    text = "${c.price} €",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = c.category,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}