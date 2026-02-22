package com.example.examen

import android.app.Application
import com.example.examen.datos.ContenedorApp
import com.example.examen.datos.UsuarioContenedorApp

class Aplicacion : Application() {
    lateinit var contenedor: ContenedorApp
    override fun onCreate() {
        super.onCreate()
        contenedor = UsuarioContenedorApp(this)
    }
}