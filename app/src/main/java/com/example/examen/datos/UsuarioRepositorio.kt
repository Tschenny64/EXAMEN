package com.example.examen.datos

import com.example.examen.conexion.ServicioApi
import com.example.examen.modelo.Serie
import com.example.examen.modelo.SerieUsuario
import com.example.examen.modelo.Usuario

interface UsuarioRepositorio {
    suspend fun obtenerSeries() : List<Serie>
    suspend fun obtenerUsuario() : Usuario
    suspend fun actualizarUsuario(id: String, usuario: Usuario): Usuario

  //  suspend fun obtenerTituloPuntuaciones() : List<SerieUsuario>

}


class ConexionUsuarioRepositorio(
    private val servicioApi: ServicioApi
) : UsuarioRepositorio {

    override suspend fun obtenerSeries(): List<Serie> = servicioApi.obtenerSeries()
    override suspend fun obtenerUsuario(): Usuario = servicioApi.obtenerUsuario()
  //  override suspend fun obtenerTituloPuntuaciones(): List<SerieUsuario> = servicioApi.obtenerTituloPuntuaciones()

    override suspend fun actualizarUsuario(id: String, usuario: Usuario): Usuario = servicioApi.actualizarUsuario(usuario)

}