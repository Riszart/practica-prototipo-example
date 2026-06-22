package com.example.interfazUser

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.viewmodel.ProductoViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.lazy.items

// Función Composable que representa la pantalla principal
@Composable
fun ProductoScreen(

    // Obtiene automáticamente el ViewModel
    viewModel: ProductoViewModel = viewModel ()
) {

    // Contexto actual para mostrar Toast
    val context = LocalContext.current

    // Estado para almacenar el ID del producto
    var id by remember { mutableStateOf("") }

    // Estado para almacenar el nombre
    var nombre by remember { mutableStateOf("") }

    // Estado para almacenar el precio
    var precio by remember { mutableStateOf("") }

    // Estado para almacenar el stock
    var stock by remember { mutableStateOf("") }

    // Contenedor principal vertical
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // Caja de texto para el nombre
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") }
        )

        // Caja de texto para el precio
        OutlinedTextField(
            value = precio,
            onValueChange = { precio = it },
            label = { Text("Precio") }
        )

        // Caja de texto para el stock
        OutlinedTextField(
            value = stock,
            onValueChange = { stock = it },
            label = { Text("Stock") }
        )

        // Espacio entre componentes
        Spacer(
            modifier = Modifier.height(10.dp)
        )

        // Botón Guardar / Actualizar
        Button(
            onClick = {

                // Si no existe ID se inserta
                if (id.isEmpty()) {

                    viewModel.guardarProducto(
                        nombre,
                        precio.toDouble(),
                        stock.toInt()
                    )

                    Toast.makeText(
                        context,
                        "Guardado",
                        Toast.LENGTH_SHORT
                    ).show()

                } else {

                    // Si existe ID se actualiza
                    viewModel.actualizarProducto(
                        id.toLong(),
                        nombre,
                        precio.toDouble(),
                        stock.toInt()
                    )

                    Toast.makeText(
                        context,
                        "Actualizado",
                        Toast.LENGTH_SHORT
                    ).show()
                }

                // Limpia los campos
                id = ""
                nombre = ""
                precio = ""
                stock = ""
            }
        ) {

            Text("Guardar")
        }

        Spacer(
            modifier = Modifier.height(10.dp)
        )

        // Lista de productos
        LazyColumn() {

            items(viewModel.productos) { producto ->

                // Tarjeta para cada producto
                Card (
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(5.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(10.dp)
                    ) {

                        // Nombre del producto
                        Text(producto.nombre)

                        // Precio
                        Text(
                            "Precio: ${producto.precio}"
                        )

                        // Stock
                        Text(
                            "Stock: ${producto.stock}"
                        )

                        // Botones de acción
                        Row() {

                            // Botón Editar
                            IconButton (
                                onClick = {

                                    // Carga datos al formulario
                                    id =
                                        producto.id.toString()

                                    nombre =
                                        producto.nombre

                                    precio =
                                        producto.precio.toString()

                                    stock =
                                        producto.stock.toString()
                                }
                            ) {

                                Icon(
                                    Icons.Default.Edit,
                                    null
                                )
                            }

                            // Botón Eliminar
                            IconButton(
                                onClick = {

                                    producto.id?.let {

                                        viewModel
                                            .eliminarProducto(it)
                                    }
                                }
                            ) {

                                Icon(
                                    Icons.Default.Delete,
                                    null
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}