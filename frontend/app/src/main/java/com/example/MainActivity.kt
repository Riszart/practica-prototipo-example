package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.interfazUser.ProductoScreen
import com.example.ui.theme.TiendaTheme

// Actividad principal de la aplicación
// Es el punto de entrada cuando se ejecuta la app
class MainActivity : ComponentActivity() {

    // Método que se ejecuta al iniciar la actividad
    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        // Llama al método de la clase padre
        super.onCreate(savedInstanceState)

        // Define el contenido visual de la aplicación
        setContent {

            // Muestra la pantalla principal de productos
            ProductoScreen()
        }
    }
}