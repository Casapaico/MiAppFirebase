package com.tecsup.miappfirebase.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth

/**
 * ACTIVIDAD 4: INICIO DE SESIÓN
 * Responde a la Pregunta 4 del laboratorio.
 * 
 * Esta pantalla permite a usuarios registrados iniciar sesión.
 * 
 * FUNCIONALIDAD:
 * - Formulario de login con email y contraseña
 * - Validación de campos
 * - Inicio de sesión usando signInWithEmailAndPassword()
 * - Mensaje de bienvenida al usuario autenticado
 * - Mostrar información del usuario actual
 * - Opción para cerrar sesión
 * 
 * NOTA: El usuario debe estar registrado primero (Actividad 3)
 * 
 * USO: Se accede desde MenuPrincipalScreen al hacer clic en "4. Inicio de Sesión"
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Actividad4Screen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var cargando by remember { mutableStateOf(false) }
    var usuarioActual by remember { mutableStateOf(FirebaseAuth.getInstance().currentUser) }
    
    val auth = FirebaseAuth.getInstance()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Actividad 4: Login") },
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
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Información teórica
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "🔓 Inicio de Sesión",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Usa signInWithEmailAndPassword() para verificar las credenciales del usuario y autenticarlo en Firebase.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            
            // Verificar si hay usuario autenticado
            if (usuarioActual != null) {
                // MOSTRAR INFORMACIÓN DEL USUARIO AUTENTICADO
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "✅ ¡Bienvenido!",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("📧 Email: ${usuarioActual?.email}")
                        Text("🆔 UID: ${usuarioActual?.uid}")
                        Text("✔️ Email verificado: ${if (usuarioActual?.isEmailVerified == true) "Sí" else "No"}")
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        // Botón para cerrar sesión
                        Button(
                            onClick = {
                                auth.signOut()
                                usuarioActual = null
                                mensaje = "🚪 Sesión cerrada"
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.error
                            )
                        ) {
                            Text("Cerrar Sesión")
                        }
                    }
                }
            } else {
                // FORMULARIO DE LOGIN (si no hay usuario autenticado)
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            "🔑 Iniciar Sesión",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        
                        // Campo de email
                        OutlinedTextField(
                            value = email,
                            onValueChange = { email = it },
                            label = { Text("Correo electrónico") },
                            placeholder = { Text("ejemplo@correo.com") },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        
                        // Campo de contraseña
                        OutlinedTextField(
                            value = password,
                            onValueChange = { password = it },
                            label = { Text("Contraseña") },
                            visualTransformation = if (passwordVisible) VisualTransformation.None 
                                                  else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                            trailingIcon = {
                                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                    Icon(
                                        if (passwordVisible) Icons.Default.Visibility 
                                        else Icons.Default.VisibilityOff,
                                        contentDescription = "Mostrar/Ocultar contraseña"
                                    )
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        // Botón de inicio de sesión
                        Button(
                            onClick = {
                                // Validaciones
                                when {
                                    email.isEmpty() || password.isEmpty() -> {
                                        mensaje = "❌ Por favor completa todos los campos"
                                    }
                                    else -> {
                                        cargando = true
                                        mensaje = "⏳ Iniciando sesión..."
                                        
                                        // USAR signInWithEmailAndPassword() para iniciar sesión
                                        auth.signInWithEmailAndPassword(email, password)
                                            .addOnCompleteListener { task ->
                                                cargando = false
                                                if (task.isSuccessful) {
                                                    // Login exitoso
                                                    val user = auth.currentUser
                                                    usuarioActual = user
                                                    mensaje = "✅ ¡Bienvenido ${user?.email}!"
                                                    // Limpiar campos
                                                    email = ""
                                                    password = ""
                                                } else {
                                                    // Error en login
                                                    mensaje = "❌ Error: ${task.exception?.message}"
                                                }
                                            }
                                    }
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = !cargando
                        ) {
                            if (cargando) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                            }
                            Text("Iniciar Sesión")
                        }
                        
                        // Mensaje de resultado
                        if (mensaje.isNotEmpty()) {
                            Card(
                                colors = CardDefaults.cardColors(
                                    containerColor = when {
                                        mensaje.contains("✅") -> MaterialTheme.colorScheme.primaryContainer
                                        mensaje.contains("❌") -> MaterialTheme.colorScheme.errorContainer
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    }
                                )
                            ) {
                                Text(
                                    mensaje,
                                    modifier = Modifier.padding(12.dp),
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
                
                // Nota informativa
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "💡 Nota:",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "Si no tienes una cuenta, primero regístrate en la Actividad 3.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}