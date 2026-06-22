package com.example.network

import com.example.model.Producto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProductoApi {

    // Obtiene la lista de productos
    @GET("api/productos")
    suspend fun listarProductos(): Response<List<Producto>>

    // Registra un nuevo producto
    @POST("api/productos")
    suspend fun guardarProducto(
        @Body producto: Producto
    ): Response<Producto>

    // Actualiza un producto existente
    @PUT("api/productos/{id}")
    suspend fun actualizarProducto(
        @Path("id") id: Long,
        @Body producto: Producto
    ): Response<Producto>

    // Elimina un producto
    @DELETE("api/productos/{id}")
    suspend fun eliminarProducto(
        @Path("id") id: Long
    ): Response<Unit>

    // Busca un producto por ID (opcional para la semana 10)
    @GET("api/productos/{id}")
    suspend fun obtenerProducto(
        @Path("id") id: Long
    ): Response<Producto>
}