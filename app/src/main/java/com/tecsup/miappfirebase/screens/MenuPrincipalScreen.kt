package com.tecsup.miappfirebase.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tecsup.miappfirebase.navigation.Screen

/**
 * MENÚ PRINCIPAL
 * Esta es la pantalla inicial de la aplicación.
 * Muestra un menú con botones para acceder a las 8 actividades del laboratorio.
 * 
 * NAVEGACIÓN:
 * Al hacer clic en cualquier botón, navega a la actividad correspondiente.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuPrincipalScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Laboratorio Firebase - Semana 11") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Selecciona una actividad:",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            // Botón para ACTIVIDAD 1 (Pregunta 1)
            MenuButton(
                texto = "1. ¿Qué es Firebase?",
                descripcion = "Conectar proyecto con Firebase",
                icono = Icons.Default.Cloud,
                onClick = { navController.navigate(Screen.Actividad1.route) }
            )
            
            // Botón para ACTIVIDAD 2 (Pregunta 2)
            MenuButton(
                texto = "2. Firestore vs Realtime DB",
                descripcion = "Crear colección 'usuarios' en Firestore",
                icono = Icons.Default.Storage,
                onClick = { navController.navigate(Screen.Actividad2.route) }
            )
            
            // Botón para ACTIVIDAD 3 (Pregunta 3)
            MenuButton(
                texto = "3. Registro de Usuario",
                descripcion = "Autenticación Email/Password",
                icono = Icons.Default.PersonAdd,
                onClick = { navController.navigate(Screen.Actividad3.route) }
            )
            
            // Botón para ACTIVIDAD 4 (Pregunta 4)
            MenuButton(
                texto = "4. Inicio de Sesión",
                descripcion = "Login con credenciales",
                icono = Icons.Default.Login,
                onClick = { navController.navigate(Screen.Actividad4.route) }
            )
            
            // Botón para ACTIVIDAD 5 (Pregunta 5)
            MenuButton(
                texto = "5. Guardar Perfil",
                descripcion = "Guardar datos adicionales en Firestore",
                icono = Icons.Default.Save,
                onClick = { navController.navigate(Screen.Actividad5.route) }
            )
            
            // Botón para ACTIVIDAD 6 (Pregunta 6)
            MenuButton(
                texto = "6. Listar Usuarios",
                descripcion = "Leer y mostrar datos de Firestore",
                icono = Icons.Default.List,
                onClick = { navController.navigate(Screen.Actividad6.route) }
            )
            
            // Botón para ACTIVIDAD 7 (Pregunta 7)
            MenuButton(
                texto = "7. Reglas de Seguridad",
                descripcion = "Configurar permisos en Firebase",
                icono = Icons.Default.Security,
                onClick = { navController.navigate(Screen.Actividad7.route) }
            )
            
            // Botón para ACTIVIDAD 8 (Pregunta 8)
            MenuButton(
                texto = "8. Subir Imagen",
                descripcion = "Firebase Storage",
                icono = Icons.Default.Image,
                onClick = { navController.navigate(Screen.Actividad8.route) }
            )
        }
    }
}

@Composable
fun MenuButton(
    texto: String,
    descripcion: String,
    icono: ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        OutlinedButton(
            onClick = onClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = icono,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column(
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        texto,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        descripcion,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            }
        }
    }
}