package com.example.examen.ui.pantallas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.examen.modelo.Usuario

@Composable
fun PantallaPuntuaciones(
    usuario: Usuario,
    onGuardar: (Usuario) -> Unit,
    modifier: Modifier = Modifier
) {
    var listaMutable by remember(usuario) { mutableStateOf(usuario.series) }
    var mostrarDialogo by remember { mutableStateOf(false) }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {

        // La lista con los botones
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(listaMutable) { serie ->
                Row(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Nombre a la izquierda
                    Text(text = serie.titulo, modifier = Modifier.weight(1f))

                    // Botones a la derecha
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Button(onClick = {
                            if (serie.puntuacion > 0) {
                                listaMutable = listaMutable.map {
                                    if (it.titulo == serie.titulo) it.copy(puntuacion = it.puntuacion - 1) else it
                                }
                            }
                        }) { Text("-") }

                        Text(text = serie.puntuacion.toString(), modifier = Modifier.padding(horizontal = 8.dp))

                        Button(onClick = {
                            if (serie.puntuacion < 10) {
                                listaMutable = listaMutable.map {
                                    if (it.titulo == serie.titulo) it.copy(puntuacion = it.puntuacion + 1) else it
                                }
                            }
                        }) { Text("+") }
                    }
                }
            }
        }

        // Botón de guardar al final
        Button(
            onClick = { mostrarDialogo = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar")
        }
    }

    if (mostrarDialogo) {
        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            confirmButton = {
                Button(onClick = {
                    onGuardar(usuario.copy(series = listaMutable))
                    mostrarDialogo = false
                }) { Text("Sí") }
            },
            dismissButton = {
                Button(onClick = {
                    mostrarDialogo = false
                }) { Text("No") }
            },
            title = { Text("¿Guardar cambios?") }
        )
    }
}