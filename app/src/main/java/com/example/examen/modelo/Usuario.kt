package com.example.examen.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Usuario(
    @SerialName("id")
    val id: String = "",

    @SerialName("nombre")
    val nombre: String = "",

    @SerialName("fechanacimiento")
    val fechanacimiento: String = "",

    @SerialName("series")
    val series: List<SerieUsuario> = emptyList()
)