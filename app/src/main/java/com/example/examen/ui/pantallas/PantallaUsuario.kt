package com.example.examen.ui.pantallas

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.Button
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.examen.R
import com.example.examen.ui.UsuarioUIState
import com.example.examen.ui.UsuarioViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Composable
fun PantallaUsuario(usuarioUIState: UsuarioUIState, viewModel: UsuarioViewModel) {

    when(usuarioUIState) {
        is UsuarioUIState.Cargando -> PantallaCargando()
        is UsuarioUIState.Error -> PantallaError()
        is UsuarioUIState.ObtenerTodosExito -> {
            val usuario = usuarioUIState.usuario

            var nombre by remember { mutableStateOf(usuario.nombre) }
            var fechaNacimiento by remember { mutableStateOf(usuario.fechanacimiento) }
            var botonFechaPulsado by remember { mutableStateOf(false) }

            Column(modifier = Modifier.padding(16.dp)) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = fechaNacimiento,
                    onValueChange = { },
                    readOnly = true,
                    label = { Text("Fecha de Nacimiento") },
                    modifier = Modifier.fillMaxWidth(),
                    trailingIcon = {
                        IconButton(onClick = { botonFechaPulsado = true }) {
                            Icon(Icons.Filled.AddCircle, contentDescription = "Seleccionar fecha")
                        }
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(onClick = {
                    val usuarioActualizado = usuario.copy(
                        nombre = nombre,
                        fechanacimiento = fechaNacimiento
                    )
                    viewModel.actualizarUsuario(usuarioActualizado)
                }) {
                    Text("Guardar cambios")
                }
            }

            // DatePicker de clase adaptado
            if (botonFechaPulsado) {
                DatePickerMostrado(
                    onConfirm = { fechaMillis ->
                        fechaMillis?.let {
                            val cal = Calendar.getInstance()
                            cal.timeInMillis = it
                            fechaNacimiento = formatFecha(cal)
                        }
                        botonFechaPulsado = false
                    },
                    onDismiss = { botonFechaPulsado = false }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerMostrado(
    onConfirm: (Long?) -> Unit,
    onDismiss: () -> Unit
) {
    val datePickerState = rememberDatePickerState()

    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = {
                onConfirm(datePickerState.selectedDateMillis)
                onDismiss()
            }) {
                Text(stringResource(R.string.aceptar))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancelar))
            }
        }
    ) {
        DatePicker(state = datePickerState)
    }
}

fun formatFecha(cal: Calendar): String {
    val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    return formato.format(cal.time)
}
