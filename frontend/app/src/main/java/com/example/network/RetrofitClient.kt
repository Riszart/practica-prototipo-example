package com.example.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Object crea una instancia única (Singleton)
// Durante toda la ejecución de la aplicación existirá un solo RetrofitClient
object RetrofitClient {

    // URL base del servidor donde se encuentra la API REST
    // Debe terminar con "/"
    //es necesario copiar la IP de la pc, se tiene que trabajar en la misma red.
    private const val BASE_URL =
        "http://192.168.0.117:8080/"

    // Crea la instancia de ProductoApi de forma perezosa (lazy)
    // Solo se construye cuando se utiliza por primera vez
    val api: ProductoApi by lazy {

        // Construcción del cliente Retrofit
        Retrofit.Builder()

            // Define la URL base para todas las peticiones
            .baseUrl(BASE_URL)

            // Agrega Gson para convertir automáticamente:
            // JSON -> Objetos Kotlin
            // Objetos Kotlin -> JSON
            .addConverterFactory(
                GsonConverterFactory.create()
            )

            // Construye la instancia Retrofit
            .build()

            // Crea la implementación automática de la interfaz ProductoApi
            .create(ProductoApi::class.java)
    }
}