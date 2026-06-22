package com.example.repository

import com.example.model.Producto
import com.example.network.RetrofitClient

class ProductoRepository {

    // Obtiene la lista de productos desde la API
    suspend fun listarProductos() =
        // Llama al método definido en ProductoApi
        RetrofitClient.api.listarProductos()

    // Guarda un nuevo producto en la base de datos
    suspend fun guardarProducto(
        // Producto que será enviado al servidor
        producto: Producto

    ) =
        // Llama al endpoint POST de la API
        RetrofitClient.api.guardarProducto(producto)

    // Actualiza un producto existente
    suspend fun actualizarProducto(
        // Identificador del producto a modificar
        id: Long,
        // Datos actualizados del producto
        producto: Producto
    ) =
        // Llama al endpoint PUT de la API
        RetrofitClient.api.actualizarProducto(
            id,
            producto
        )

    // Elimina un producto según su ID
    suspend fun eliminarProducto(

        // ID del producto a eliminar
        id: Long

    ) =

        // Llama al endpoint DELETE de la API
        RetrofitClient.api.eliminarProducto(id)
}