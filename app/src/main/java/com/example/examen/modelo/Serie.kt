package com.example.examen.modelo

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Serie(
    @SerialName("id")
    val id: String = "",

    @SerialName("titulo")
    val titulo: String = "",

    @SerialName("temporadas")
    val temporadas: Int = 0
)