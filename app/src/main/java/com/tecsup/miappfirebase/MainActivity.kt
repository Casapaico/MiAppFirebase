package com.tecsup.miappfirebase

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.tecsup.miappfirebase.navigation.AppNavigation

/**
 * MAIN ACTIVITY
 * Esta es la actividad principal de la aplicación.
 * Se ejecuta cuando se inicia la app y configura el sistema de navegación.
 * 
 * FLUJO DE LA APP:
 * MainActivity → AppNavigation() → MenuPrincipalScreen (pantalla inicial)
 * 
 * Desde el menú, el usuario puede navegar a cualquiera de las 8 actividades.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    // Iniciar el sistema de navegación
                    // Esto carga automáticamente MenuPrincipalScreen como pantalla inicial
                    AppNavigation()
                }
            }
        }
    }
}