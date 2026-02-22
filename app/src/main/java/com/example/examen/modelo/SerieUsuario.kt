package com.example.examen.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SerieUsuario(
    @SerialName("titulo")
    val titulo: String = "",

    @SerialName("temporadas")
    val temporadas: List<Int> = emptyList(),

    @SerialName("puntuacion")
    var puntuacion: Int = 0,
)