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
 * ACTIVIDAD 7: REGLAS DE SEGURIDAD EN FIREBASE
 * Responde a la Pregunta 7 del laboratorio.
 * 
 * Esta pantalla explica qué son las reglas de seguridad en Firebase
 * y muestra ejemplos de configuración para Firestore y Storage.
 * 
 * CONTENIDO:
 * - Explicación de qué son las reglas de seguridad
 * - Para qué sirven (proteger datos, validar permisos)
 * - Ejemplos de reglas para Firestore
 * - Ejemplos de reglas para Storage
 * - Instrucciones de cómo configurarlas en Firebase Console
 * 
 * REGLAS DE SEGURIDAD:
 * - Controlan quién puede leer/escribir datos
 * - Se evalúan antes de cada operación
 * - Pueden validar la autenticación del usuario
 * - Pueden validar la estructura de los datos
 * 
 * USO: Se accede desde MenuPrincipalScreen al hacer clic en "7. Reglas de Seguridad"
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Actividad7Screen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Actividad 7: Reglas de Seguridad") },
                navigationIcon = {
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
                        "¿Qué función cumplen las reglas de seguridad en Firebase?",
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
                        "Las reglas de seguridad en Firebase controlan el acceso a los datos y archivos. Determinan:",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("• Quién puede leer datos (read)", style = MaterialTheme.typography.bodyMedium)
                    Text("• Quién puede escribir datos (write/create/update/delete)", style = MaterialTheme.typography.bodyMedium)
                    Text("• Validación de estructura de datos", style = MaterialTheme.typography.bodyMedium)
                    Text("• Protección contra accesos no autorizados", style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Se evalúan en el servidor ANTES de cada operación, por lo que son muy seguras.",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            
            // Pasos para configurar
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "🔧 Cómo configurar en Firebase Console:",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    
                    PasoItem("1", "Ir a Firebase Console → Firestore Database")
                    PasoItem("2", "Click en pestaña 'Reglas'")
                    PasoItem("3", "Editar las reglas según tus necesidades")
                    PasoItem("4", "Click en 'Publicar' para aplicar cambios")
                }
            }
            
            // Reglas de Firestore - Ejemplo 1
            Card {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "💻 Ejemplo 1: Solo usuarios autenticados",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Permite leer y escribir solo si el usuario está autenticado:",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(
                            """
                            rules_version = '2';
                            service cloud.firestore {
                              match /databases/{database}/documents {
                                // Permitir lectura/escritura solo a usuarios autenticados
                                match /{document=**} {
                                  allow read, write: if request.auth != null;
                                }
                              }
                            }
                            """.trimIndent(),
                            modifier = Modifier.padding(12.dp),
                            style = MaterialTheme.typography.bodySmall,
                            fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                        )
                    }
                }
            }
            
            // Reglas de Firestore - Ejemplo 2
            Card {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "💻 Ejemplo 2: Cada usuario solo sus datos",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Permite que cada usuario solo lea y escriba sus propios datos:",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(
                            """
                            rules_version = '2';
                            service cloud.firestore {
                              match /databases/{database}/documents {
                                // Solo el propietario puede leer/escribir
                                match /perfiles/{userId} {
                                  allow read, write: if request.auth != null 
                                    && request.auth.uid == userId;
                                }
                                
                                // Todos pueden leer usuarios, solo propietario escribe
                                match /usuarios/{userId} {
                                  allow read: if request.auth != null;
                                  allow write: if request.auth != null 
                                    && request.auth.uid == userId;
                                }
                              }
                            }
                            """.trimIndent(),
                            modifier = Modifier.padding(12.dp),
                            style = MaterialTheme.typography.bodySmall,
                            fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                        )
                    }
                }
            }
            
            // Reglas de Storage
            Card {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "💻 Ejemplo 3: Reglas para Storage",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Permite subir imágenes solo a usuarios autenticados:",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(
                            """
                            rules_version = '2';
                            service firebase.storage {
                              match /b/{bucket}/o {
                                // Solo usuarios autenticados pueden subir imágenes
                                match /images/{imageId} {
                                  allow read: if true;  // Todos pueden leer
                                  allow write: if request.auth != null
                                    && request.resource.size < 5 * 1024 * 1024  // Máx 5MB
                                    && request.resource.contentType.matches('image/.*');
                                }
                                
                                // Archivos privados por usuario
                                match /users/{userId}/{allPaths=**} {
                                  allow read, write: if request.auth != null
                                    && request.auth.uid == userId;
                                }
                              }
                            }
                            """.trimIndent(),
                            modifier = Modifier.padding(12.dp),
                            style = MaterialTheme.typography.bodySmall,
                            fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                        )
                    }
                }
            }
            
            // Explicación de sintaxis
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "📚 Sintaxis importante:",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("• request.auth != null → Usuario autenticado", style = MaterialTheme.typography.bodySmall)
                    Text("• request.auth.uid → ID del usuario", style = MaterialTheme.typography.bodySmall)
                    Text("• allow read → Permite leer", style = MaterialTheme.typography.bodySmall)
                    Text("• allow write → Permite crear/actualizar/eliminar", style = MaterialTheme.typography.bodySmall)
                    Text("• allow create, update, delete → Permisos específicos", style = MaterialTheme.typography.bodySmall)
                    Text("• request.resource → Datos que se van a escribir", style = MaterialTheme.typography.bodySmall)
                    Text("• resource → Datos existentes", style = MaterialTheme.typography.bodySmall)
                }
            }
            
            // Advertencia
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "⚠️ IMPORTANTE:",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Nunca uses las reglas de 'modo de prueba' (allow read, write: if true) en producción. Esto permite que cualquiera lea o modifique tus datos.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
        }
    }
}