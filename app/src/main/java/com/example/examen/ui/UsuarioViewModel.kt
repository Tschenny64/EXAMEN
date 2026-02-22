package com.example.examen.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.examen.Aplicacion
import com.example.examen.datos.UsuarioRepositorio
import com.example.examen.modelo.Serie
import com.example.examen.modelo.SerieUsuario
import com.example.examen.modelo.Usuario
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


sealed interface UsuarioUIState{
    data class ObtenerTodosExito(
        val listaSeries: List<Serie>,
        val listaTituloPuntuaciones: List<SerieUsuario>,
        val usuario: Usuario
    ) : UsuarioUIState


    object Error : UsuarioUIState
    object Cargando : UsuarioUIState
}
class UsuarioViewModel(
    private val usuarioRepositorio: UsuarioRepositorio
) : ViewModel() {

    var usuarioUIState: UsuarioUIState by mutableStateOf(UsuarioUIState.Cargando)
        private set


    init {
        obtenerTodos()
    }

    fun obtenerTodos() {
        viewModelScope.launch {
            usuarioUIState = UsuarioUIState.Cargando
            usuarioUIState = try {
                val listaSeries = usuarioRepositorio.obtenerSeries()
                val usuario = usuarioRepositorio.obtenerUsuario()

                val listaTituloPuntuaciones = usuario.series

                UsuarioUIState.ObtenerTodosExito(listaSeries,listaTituloPuntuaciones = listaTituloPuntuaciones, usuario)

            } catch (e: Exception) {
                UsuarioUIState.Error
            }
        }
    }

    // CORRECTO: Recibe solo el objeto
    fun actualizarUsuario(usuarioActualizado: Usuario) {
        viewModelScope.launch {
            try {
                // Usamos el id que ya viene dentro del objeto: usuarioActualizado.id
                usuarioRepositorio.actualizarUsuario(usuarioActualizado.id, usuarioActualizado)
                obtenerTodos()
            } catch (e: Exception) {
                usuarioUIState = UsuarioUIState.Error
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val aplicacion = (this[APPLICATION_KEY] as Aplicacion)
                val usuarioRepositorio = aplicacion.contenedor.usuarioRepositorio
                UsuarioViewModel(
                    usuarioRepositorio = usuarioRepositorio
                )
            }
        }
    }


}