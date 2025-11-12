package com.tecsup.miappfirebase.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

/**
 * ACTIVIDAD 1: ¿QUÉ ES FIREBASE?
 * Responde a la Pregunta 1 del laboratorio.
 * 
 * Esta pantalla explica qué es Firebase y muestra los pasos
 * para conectar un proyecto Android con Firebase.
 * 
 * OBJETIVO: Entender los servicios de Firebase y conectar la app.
 * 
 * USO: Se accede desde el MenuPrincipalScreen al hacer clic en el botón "1. ¿Qué es Firebase?"
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Actividad1Screen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Actividad 1: ¿Qué es Firebase?") },
                navigationIcon = {
                    // Botón para volver al menú principal
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Pregunta
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "❓ Pregunta:",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "¿Qué es Firebase y para qué se utiliza en una aplicación móvil?",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
            
            // Respuesta
            Card {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "📝 Respuesta:",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Firebase es una plataforma de desarrollo móvil y web de Google (BaaS - Backend as a Service) que ofrece servicios en la nube para facilitar el desarrollo de aplicaciones sin necesidad de crear un servidor backend propio.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        "Servicios principales de Firebase:",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("• Authentication (Auth): Autenticación de usuarios", style = MaterialTheme.typography.bodyMedium)
                    Text("• Firestore: Base de datos NoSQL en tiempo real", style = MaterialTheme.typography.bodyMedium)
                    Text("• Storage: Almacenamiento de archivos (imágenes, videos)", style = MaterialTheme.typography.bodyMedium)
                    Text("• Cloud Messaging: Notificaciones push", style = MaterialTheme.typography.bodyMedium)
                    Text("• Analytics: Análisis del comportamiento de usuarios", style = MaterialTheme.typography.bodyMedium)
                    Text("• Hosting: Alojamiento de aplicaciones web", style = MaterialTheme.typography.bodyMedium)
                    Text("• Realtime Database: Base de datos JSON en tiempo real", style = MaterialTheme.typography.bodyMedium)
                }
            }
            
            // Pasos para conectar Firebase
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "🔧 Pasos para conectar Firebase:",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    PasoItem("1", "Ir a https://firebase.google.com")
                    PasoItem("2", "Crear nuevo proyecto o usar existente")
                    PasoItem("3", "Agregar app Android al proyecto")
                    PasoItem("4", "Registrar package name: com.project.miappfirebase")
                    PasoItem("5", "Descargar archivo google-services.json")
                    PasoItem("6", "Colocar google-services.json en app/")
                    PasoItem("7", "Agregar plugin en build.gradle.kts")
                    PasoItem("8", "Sincronizar proyecto (Sync Now)")
                }
            }
            
            // Código de configuración
            Card {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "💻 Configuración en build.gradle.kts:",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(
                            """
                            // Project-level build.gradle.kts
                            plugins {
                                id("com.google.gms.google-services") version "4.4.0" apply false
                            }
                            
                            // Module-level build.gradle.kts
                            plugins {
                                id("com.android.application")
                                id("org.jetbrains.kotlin.android")
                                id("com.google.gms.google-services")
                            }
                            
                            dependencies {
                                // Firebase BOM
                                implementation(platform("com.google.firebase:firebase-bom:32.7.0"))
                                implementation("com.google.firebase:firebase-auth-ktx")
                                implementation("com.google.firebase:firebase-firestore-ktx")
                                implementation("com.google.firebase:firebase-storage-ktx")
                            }
                            """.trimIndent(),
                            modifier = Modifier.padding(12.dp),
                            style = MaterialTheme.typography.bodySmall,
                            fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                        )
                    }
                }
            }
            
            Text(
                "✅ Con estos pasos tu app está conectada con Firebase y lista para usar sus servicios.",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun PasoItem(numero: String, texto: String) {
    Row(modifier = Modifier.padding(vertical = 4.dp)) {
        Surface(
            shape = MaterialTheme.shapes.small,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(24.dp)
        ) {
            Box(contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text(
                    numero,
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(texto, style = MaterialTheme.typography.bodyMedium)
    }
}