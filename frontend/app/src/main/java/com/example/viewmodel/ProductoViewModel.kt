package com.example.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.model.Producto
import com.example.repository.ProductoRepository
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class ProductoViewModel : ViewModel() {

    private val repository = ProductoRepository()

    var productos by mutableStateOf(
        listOf<Producto>()
    )
        private set

    // Estado de carga
    var cargando by mutableStateOf(false)
        private set

    // Mensaje de éxito
    var mensaje by mutableStateOf("")
        private set

    // Mensaje de error
    var error by mutableStateOf("")
        private set

    init {
        listarProductos()
    }

    fun listarProductos() {

        viewModelScope.launch {
            cargando = true
            error = ""
            mensaje = ""

            try {
                val response = repository.listarProductos()

                Log.i("API", "isSuccessful: ${response.isSuccessful}")
                Log.i("API", "code: ${response.code()}")
                Log.i("API", "message: ${response.message()}")
                Log.i("API", "body: ${response.body()}")

                if (response.isSuccessful) {
                    productos = response.body() ?: emptyList()
                    mensaje = "Productos cargados correctamente"

                    Log.i(
                        "API",
                        "HTTP ${response.code()}"
                    )
                } else {
                    error ="Error HTTP ${response.code()}"
                    Log.e(
                        "API",
                        "Error HTTP ${response.code()} - ${response.message()}"
                    )
                }
            } catch (e: Exception) {
                error = e.message ?: "Error desconocido"
                Log.e("API",  "Excepción: ${e.message}")
            } finally {
                cargando = false
            }
        }
    }

    fun guardarProducto(
        nombre: String,
        precio: Double,
        stock: Int
    ) {
        viewModelScope.launch {
            try {
                val response =
                    repository.guardarProducto(
                        Producto(
                            nombre = nombre,
                            precio = precio,
                            stock = stock
                        )
                    )
                if (response.isSuccessful) {
                    mensaje = "Producto registrado correctamente"
                    listarProductos()
                } else {
                    error = "Error al registrar. HTTP ${response.code()}"
                }
            } catch (e: Exception) {
                error = e.message ?: "Error al registrar"
            }
        }
    }

    fun actualizarProducto(
        id: Long,
        nombre: String,
        precio: Double,
        stock: Int
    ) {
        viewModelScope.launch {
            try {
                val response = repository.actualizarProducto(
                        id,
                        Producto(
                            id = id,
                            nombre = nombre,
                            precio = precio,
                            stock = stock
                        )
                    )

                if (response.isSuccessful) {
                    mensaje = "Producto actualizado correctamente"
                    listarProductos()
                } else {
                    error =  "Error al actualizar. HTTP ${response.code()}"
                }

            } catch (e: Exception) {
                error = e.message ?: "Error al actualizar"
            }
        }
    }

    fun eliminarProducto(id: Long) {
        viewModelScope.launch {
            try {
                val response = repository.eliminarProducto(id)
                if (response.isSuccessful) {
                    mensaje = "Producto eliminado correctamente"
                    listarProductos()
                } else {
                    error = "Error al eliminar. HTTP ${response.code()}"
                }
            } catch (e: Exception) {
                error = e.message ?: "Error al eliminar"
            }
        }
    }
}