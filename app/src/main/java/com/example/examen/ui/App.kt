package com.example.examen.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.AddCircle
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.examen.R
import com.example.examen.modelo.Ruta
import com.example.examen.modelo.Serie
import com.example.examen.modelo.SerieUsuario
import com.example.examen.ui.pantallas.PantallaSerie
import com.example.examen.ui.pantallas.PantallaTemporadas
import com.example.examen.ui.pantallas.PantallaUsuario
import com.example.examen.ui.UsuarioUIState
import com.example.examen.ui.UsuarioViewModel
import com.example.examen.ui.pantallas.PantallaPuntuaciones

enum class Pantallas(@StringRes val titulo: Int) {
    Series(titulo = R.string.pantalla_series),
    Usuario(titulo = R.string.pantalla_usuario),
    Temporadas(titulo = R.string.pantalla_temporadas),
    Puntuaciones(titulo = R.string.pantalla_puntuaciones)
}

val listaRutas = listOf(
    Ruta(Pantallas.Series.titulo, Pantallas.Series.name, Icons.Filled.AddCircle, Icons.Outlined.AddCircle),
    Ruta(Pantallas.Usuario.titulo, Pantallas.Usuario.name, Icons.Filled.Star, Icons.Outlined.Star),
    Ruta(Pantallas.Puntuaciones.titulo, Pantallas.Puntuaciones.name, Icons.Filled.Email, Icons.Outlined.Email)
)

@Composable
fun App(
    viewModel: UsuarioViewModel = viewModel(factory = UsuarioViewModel.Factory),
    navController: NavHostController = rememberNavController()
) {

    val backStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = backStackEntry?.destination?.route

    // Detecta rutas dinámicas de temporadas
    val pantallaActual = when {
        rutaActual?.startsWith("temporadas/") == true -> Pantallas.Temporadas
        else -> Pantallas.valueOf(rutaActual ?: Pantallas.Series.name)
    }

    var selectedItem by remember { mutableIntStateOf(0) }
    val mostrarBotonAtras = pantallaActual == Pantallas.Temporadas
    Scaffold(
        topBar = {
            AppTopBar(
                pantallaActual = pantallaActual,
                puedeNavegarAtras = mostrarBotonAtras ,
                onNavegarAtras = { navController.navigateUp() }
            )
        },
        bottomBar = {
            NavigationBar {
                listaRutas.forEachIndexed { index, ruta ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = if (selectedItem == index) ruta.iconoLleno else ruta.iconoVacio,
                                contentDescription = stringResource(ruta.titulo)
                            )
                        },
                        label = { Text(stringResource(ruta.titulo)) },
                        selected = selectedItem == index,
                        onClick = {
                            selectedItem = index
                            navController.navigate(ruta.ruta) {
                                launchSingleTop = true
                            }
                        }
                    )
                }
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        val uiState = viewModel.usuarioUIState

        NavHost(
            navController = navController,
            startDestination = Pantallas.Series.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Pantallas.Series.name) {
                val listaSeries = (uiState as? UsuarioUIState.ObtenerTodosExito)?.listaSeries ?: emptyList()
                PantallaSerie(
                    series = listaSeries,
                    navController = navController
                )
            }
            // Pantalla de temporadas
            composable("temporadas/{id}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("id")
                val serie = (uiState as? UsuarioUIState.ObtenerTodosExito)
                    ?.listaSeries
                    ?.find { it.id == id }

                serie?.let {
                    PantallaTemporadas(serie = it)
                }
            }

            composable(Pantallas.Usuario.name) {
                PantallaUsuario(
                    usuarioUIState = viewModel.usuarioUIState,
                    viewModel = viewModel
                )
            }
            composable(Pantallas.Puntuaciones.name) {
                val state = viewModel.usuarioUIState
                if (state is UsuarioUIState.ObtenerTodosExito) {
                    PantallaPuntuaciones(
                        usuario = state.usuario, // Pasas el usuario entero
                        onGuardar = { usuarioEditado ->
                            viewModel.actualizarUsuario(usuarioEditado)
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    pantallaActual: Pantallas,
    puedeNavegarAtras: Boolean,
    onNavegarAtras: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(text = stringResource(id = pantallaActual.titulo)) },
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        navigationIcon = {
            if (puedeNavegarAtras) {
                IconButton(onClick = onNavegarAtras) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(id = R.string.atras)
                    )
                }
            }
        },
        modifier = modifier
    )
}