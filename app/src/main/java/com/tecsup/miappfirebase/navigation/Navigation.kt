package com.tecsup.miappfirebase.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.tecsup.miappfirebase.screens.*

// Definición de rutas
sealed class Screen(val route: String, val title: String) {
    object Menu : Screen("menu", "Menú Principal")
    object Actividad1 : Screen("actividad1", "1. Conectar Firebase")
    object Actividad2 : Screen("actividad2", "2. Crear Colección Firestore")
    object Actividad3 : Screen("actividad3", "3. Registro Email/Password")
    object Actividad4 : Screen("actividad4", "4. Login")
    object Actividad5 : Screen("actividad5", "5. Guardar Perfil")
    object Actividad6 : Screen("actividad6", "6. Listar Usuarios")
    object Actividad7 : Screen("actividad7", "7. Reglas de Seguridad")
    object Actividad8 : Screen("actividad8", "8. Subir Imagen Storage")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = Screen.Menu.route
    ) {
        // PANTALLA DE MENÚ PRINCIPAL - Punto de entrada de la app
        composable(Screen.Menu.route) {
            MenuPrincipalScreen(navController)
        }
        
        // ACTIVIDAD 1: Conectar Firebase (Pregunta 1)
        composable(Screen.Actividad1.route) {
            Actividad1Screen(navController)
        }
        
        // ACTIVIDAD 2: Crear colección en Firestore (Pregunta 2)
        composable(Screen.Actividad2.route) {
            Actividad2Screen(navController)
        }
        
        // ACTIVIDAD 3: Registro con email/password (Pregunta 3)
        composable(Screen.Actividad3.route) {
            Actividad3Screen(navController)
        }
        
        // ACTIVIDAD 4: Login (Pregunta 4)
        composable(Screen.Actividad4.route) {
            Actividad4Screen(navController)
        }
        
        // ACTIVIDAD 5: Guardar perfil en Firestore (Pregunta 5)
        composable(Screen.Actividad5.route) {
            Actividad5Screen(navController)
        }
        
        // ACTIVIDAD 6: Leer y mostrar usuarios (Pregunta 6)
        composable(Screen.Actividad6.route) {
            Actividad6Screen(navController)
        }
        
        // ACTIVIDAD 7: Reglas de seguridad (Pregunta 7)
        composable(Screen.Actividad7.route) {
            Actividad7Screen(navController)
        }
        
        // ACTIVIDAD 8: Subir imagen a Storage (Pregunta 8)
        composable(Screen.Actividad8.route) {
            Actividad8Screen(navController)
        }
    }
}