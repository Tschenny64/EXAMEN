    package com.example.examen.conexion

    import com.example.examen.modelo.Serie
    import com.example.examen.modelo.SerieUsuario
    import com.example.examen.modelo.Usuario
    import retrofit2.http.Body
    import retrofit2.http.GET
    import retrofit2.http.PUT
    import retrofit2.http.Path

    interface ServicioApi {

        @GET("series")
        suspend fun obtenerSeries(): List<Serie>

        @GET("usuario")
        suspend fun obtenerUsuario(): Usuario

        @PUT("usuario")
        suspend fun actualizarUsuario(
            @Body usuario: Usuario
        ): Usuario

    }