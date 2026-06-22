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

    // ============================
    // VARIABLES DEL FORMULARIO
    // ============================
    // Estado para almacenar el ID del producto
    var id by remember { mutableStateOf("") }
    // Estado para almacenar el nombre
    var nombre by remember { mutableStateOf("") }
    // Estado para almacenar el precio
    var precio by remember { mutableStateOf("") }
    // Estado para almacenar el stock
    var stock by remember { mutableStateOf("") }

    // ============================
    // VARIABLES PARA VALIDACIONES
    // ============================
    // Indica si nombre tiene error
    var nombreError by remember {
        mutableStateOf(false)
    }
    // Indica si precio tiene error
    var precioError by remember {
        mutableStateOf(false)
    }
    // Indica si stock tiene error
    var stockError by remember {
        mutableStateOf(false)
    }

    // Contenedor principal vertical
    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // ============================
        // CAMPO NOMBRE
        // ============================
        OutlinedTextField(
            value = nombre,
            onValueChange = {
                nombre = it
                nombreError = it.isBlank()
            },
            label = { Text("Nombre") },
            isError = nombreError
        )
        // Mensaje de error
        if(nombreError){
            Text( text = "El nombre es obligatorio" )
        }

        // ============================
        // CAMPO PRECIO
        // ============================
        // Caja de texto para el precio
        OutlinedTextField(
            value = precio,
            onValueChange = {
                precio = it
                // Intenta convertir a número
                // Si falla genera error
                precioError =
                    it.toDoubleOrNull() == null
            },
            label = { Text("Precio") },
            isError = precioError
        )
        if(precioError){
            Text( "Ingrese un precio válido" )
        }

        // ============================
        // CAMPO STOCK
        // ============================
        // Caja de texto para el stock
        OutlinedTextField(
            value = stock,
            onValueChange = {
                stock = it
                // Valida número entero
                stockError = it.toIntOrNull() == null
            },
            label = { Text("Stock") },
            isError = stockError
        )
        if(stockError){
            Text( "Ingrese un stock válido" )
        }

        // Espacio entre componentes
        Spacer(
            modifier = Modifier.height(10.dp)
        )

        // ============================
        // BOTÓN GUARDAR / ACTUALIZAR
        // ============================
        Button(
            onClick = {
                // Ejecuta nuevamente validaciones
                nombreError = nombre.isBlank()
                precioError = precio.toDoubleOrNull() == null
                stockError = stock.toIntOrNull() == null
                // Solo continúa si todo es correcto
                if(
                    !nombreError &&
                    !precioError &&
                    !stockError
                ){
                    // Nuevo registro
                    if(id.isEmpty()){

                        viewModel.guardarProducto(
                            nombre,
                            precio.toDouble(),
                            stock.toInt()
                        )

                        Toast.makeText(
                            context,
                            "Producto guardado",
                            Toast.LENGTH_SHORT
                        ).show()
                    }else{
                        // Actualización
                        viewModel.actualizarProducto(
                            id.toLong(),
                            nombre,
                            precio.toDouble(),
                            stock.toInt()
                        )

                        Toast.makeText(
                            context,
                            "Producto actualizado",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                    // Limpia formulario
                    id=""
                    nombre=""
                    precio=""
                    stock=""
                }
            }
        ){
            Text( "Guardar" )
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
                        Text( "Precio: ${producto.precio}"
                        )
                        // Stock
                        Text( "Stock: ${producto.stock}"
                        )
                        // Botones de acción
                        Row() {
                            // Botón Editar
                            IconButton (
                                onClick = {
                                    // Carga datos al formulario
                                    id = producto.id.toString()
                                    nombre = producto.nombre
                                    precio = producto.precio.toString()
                                    stock = producto.stock.toString()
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