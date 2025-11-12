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
 * ACTIVIDAD 3: REGISTRO CON EMAIL Y CONTRASEÑA
 * Responde a la Pregunta 3 del laboratorio.
 * 
 * Esta pantalla permite registrar nuevos usuarios usando Firebase Authentication.
 * 
 * FUNCIONALIDAD:
 * - Formulario de registro con email y contraseña
 * - Validación de campos (email no vacío, contraseña mínimo 6 caracteres)
 * - Confirmación de contraseña
 * - Creación de usuario en Firebase Auth usando createUserWithEmailAndPassword()
 * - Mensajes de éxito o error
 * - Mostrar/ocultar contraseña
 * 
 * IMPORTANTE: Debes habilitar el método Email/Password en Firebase Console:
 * Authentication → Sign-in method → Email/Password → Enable
 * 
 * USO: Se accede desde MenuPrincipalScreen al hacer clic en "3. Registro de Usuario"
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Actividad3Screen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var cargando by remember { mutableStateOf(false) }
    
    // Instancia de Firebase Authentication
    val auth = FirebaseAuth.getInstance()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Actividad 3: Registro") },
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
            // Información teórica sobre Authentication
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "🔐 Autenticación con Email/Password",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Firebase Authentication permite crear cuentas de usuario de forma segura usando correo electrónico y contraseña. Firebase se encarga de:",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("• Cifrado seguro de contraseñas", style = MaterialTheme.typography.bodySmall)
                    Text("• Gestión de sesiones", style = MaterialTheme.typography.bodySmall)
                    Text("• Validación de emails", style = MaterialTheme.typography.bodySmall)
                    Text("• Recuperación de contraseña", style = MaterialTheme.typography.bodySmall)
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Formulario de registro
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        "📝 Crear Nueva Cuenta",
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
                        placeholder = { Text("Mínimo 6 caracteres") },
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
                    
                    // Confirmar contraseña
                    OutlinedTextField(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it },
                        label = { Text("Confirmar contraseña") },
                        visualTransformation = if (passwordVisible) VisualTransformation.None 
                                              else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        isError = confirmPassword.isNotEmpty() && password != confirmPassword
                    )
                    
                    // Mensaje de error si las contraseñas no coinciden
                    if (confirmPassword.isNotEmpty() && password != confirmPassword) {
                        Text(
                            "⚠️ Las contraseñas no coinciden",
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Botón de registro
                    Button(
                        onClick = {
                            // Validaciones antes de registrar
                            when {
                                email.isEmpty() || password.isEmpty() -> {
                                    mensaje = "❌ Por favor completa todos los campos"
                                }
                                password.length < 6 -> {
                                    mensaje = "❌ La contraseña debe tener al menos 6 caracteres"
                                }
                                password != confirmPassword -> {
                                    mensaje = "❌ Las contraseñas no coinciden"
                                }
                                else -> {
                                    cargando = true
                                    mensaje = "⏳ Registrando usuario..."
                                    
                                    // USAR createUserWithEmailAndPassword() para registrar usuario
                                    auth.createUserWithEmailAndPassword(email, password)
                                        .addOnCompleteListener { task ->
                                            cargando = false
                                            if (task.isSuccessful) {
                                                // Usuario registrado exitosamente
                                                val user = auth.currentUser
                                                mensaje = "✅ Usuario registrado exitosamente\n" +
                                                         "Email: ${user?.email}\n" +
                                                         "UID: ${user?.uid}"
                                                // Limpiar campos
                                                email = ""
                                                password = ""
                                                confirmPassword = ""
                                            } else {
                                                // Error al registrar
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
                        Text("Registrar Usuario")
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
            
            // Instrucciones adicionales
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "💡 Requisitos previos:",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "Para usar este método, debes habilitar 'Email/Password' en Firebase Console → Authentication → Sign-in method",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}