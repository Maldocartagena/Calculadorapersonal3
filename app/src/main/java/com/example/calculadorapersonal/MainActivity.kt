package com.example.calculadorapersonal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.calculadorapersonal.navigation.AppNavigation
import com.example.calculadorapersonal.ui.theme.CalculadorapersonalTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Aquí ejecutamos el tema general de la app
            CalculadorapersonalTheme {
                // Ahora usamos la navegación en lugar de llamar directamente a Calculadora
                AppNavigation()
            }
        }
    }
}