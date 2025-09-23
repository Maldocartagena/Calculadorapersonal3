package com.example.calculadorapersonal.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.calculadorapersonal.ui.Calculadora
import com.example.calculadorapersonal.ui.HistorialScreen

// Composable maneja la navegacion entre pantallas

@Composable 
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = "calculadora"
    ) {
        // Pantalla de calculadora (interfaz inicial)
        composable("calculadora") {
            Calculadora(
                onNavigateToHistorial = {
                    navController.navigate("historial")
                }
            )
        }
 // Pantalla de historial
        composable("historial") {
            HistorialScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}