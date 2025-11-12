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
import com.google.firebase.firestore.FirebaseFirestore

/**
 * ACTIVIDAD 5: GUARDAR PERFIL EN FIRESTORE
 * Responde a la Pregunta 5 del laboratorio.
 * 
 * Esta pantalla permite registrar un usuario y guardar información adicional
 * en Firestore (nombre completo, rol, etc.)
 * 
 * FUNCIONALIDAD:
 * - Formulario completo de registro (email, password, nombre completo, rol)
 * - Crear usuario en Firebase Auth
 * - Guardar perfil adicional en Firestore usando el UID como ID del documento
 * - Colección "perfiles" con campos: nombreCompleto, email, rol, fechaRegistro
 * 
 * FLUJO:
 * 1. Registrar usuario en Auth con createUserWithEmailAndPassword()
 * 2. Obtener el UID del usuario creado
 * 3. Crear documento en Firestore con el UID como ID
 * 4. Guardar información adicional del perfil
 * 
 * USO: Se accede desde MenuPrincipalScreen al hacer clic en "5. Guardar Perfil"
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Actividad5Screen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var nombreCompleto by remember { mutableStateOf("") }
    var rol by remember { mutableStateOf("Alumno") }
    var mensaje by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var cargando by remember { mutableStateOf(false) }
    
    val auth = FirebaseAuth.getInstance()
    val db = FirebaseFirestore.getInstance()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Actividad 5: Guardar Perfil") },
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
                        "💾 Guardar Perfil en Firestore",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Después de crear un usuario en Auth, puedes guardar información adicional en Firestore usando el UID del usuario como ID del documento.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Pasos:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
                    Text("1. Crear usuario con Auth", style = MaterialTheme.typography.bodySmall)
                    Text("2. Obtener UID del usuario", style = MaterialTheme.typography.bodySmall)
                    Text("3. Crear documento en 'perfiles'", style = MaterialTheme.typography.bodySmall)
                    Text("4. Guardar datos adicionales", style = MaterialTheme.typography.bodySmall)
                }
            }
            
            // Formulario de registro completo
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        "📝 Registro Completo",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    
                    // Campo nombre completo
                    OutlinedTextField(
                        value = nombreCompleto,
                        onValueChange = { nombreCompleto = it },
                        label = { Text("Nombre Completo") },
                        placeholder = { Text("Juan Pérez") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    
                    // Campo email
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Correo electrónico") },
                        placeholder = { Text("ejemplo@correo.com") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    
                    // Campo contraseña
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
                                    contentDescription = "Mostrar/Ocultar"
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    
                    // Selector de rol
                    var expanded by remember { mutableStateOf(false) }
                    val roles = listOf("Alumno", "Profesor", "Administrador")
                    
                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded }
                    ) {
                        OutlinedTextField(
                            value = rol,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Rol") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                            modifier = Modifier.fillMaxWidth().menuAnchor()
                        )
                        
                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            roles.forEach { selectionOption ->
                                DropdownMenuItem(
                                    text = { Text(selectionOption) },
                                    onClick = {
                                        rol = selectionOption
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    // Botón de registro
                    Button(
                        onClick = {
                            when {
                                nombreCompleto.isEmpty() || email.isEmpty() || password.isEmpty() -> {
                                    mensaje = "❌ Por favor completa todos los campos"
                                }
                                password.length < 6 -> {
                                    mensaje = "❌ La contraseña debe tener al menos 6 caracteres"
                                }
                                else -> {
                                    cargando = true
                                    mensaje = "⏳ Creando usuario y perfil..."
                                    
                                    // PASO 1: Crear usuario en Firebase Auth
                                    auth.createUserWithEmailAndPassword(email, password)
                                        .addOnCompleteListener { task ->
                                            if (task.isSuccessful) {
                                                // PASO 2: Obtener el UID del usuario creado
                                                val userId = auth.currentUser?.uid
                                                
                                                // PASO 3: Crear documento en Firestore
                                                // Usar el UID como ID del documento
                                                val perfil = hashMapOf(
                                                    "nombreCompleto" to nombreCompleto,
                                                    "email" to email,
                                                    "rol" to rol,
                                                    "fechaRegistro" to com.google.firebase.Timestamp.now()
                                                )
                                                
                                                userId?.let { uid ->
                                                    // PASO 4: Guardar en colección "perfiles"
                                                    db.collection("perfiles")
                                                        .document(uid)  // Usar UID como ID del documento
                                                        .set(perfil)
                                                        .addOnSuccessListener {
                                                            cargando = false
                                                            mensaje = "✅ Usuario y perfil creados exitosamente\n" +
                                                                     "UID: $uid\n" +
                                                                     "Nombre: $nombreCompleto\n" +
                                                                     "Rol: $rol"
                                                            // Limpiar campos
                                                            nombreCompleto = ""
                                                            email = ""
                                                            password = ""
                                                            rol = "Alumno"
                                                        }
                                                        .addOnFailureListener { e ->
                                                            cargando = false
                                                            mensaje = "❌ Error al guardar perfil: ${e.message}"
                                                        }
                                                }
                                            } else {
                                                cargando = false
                                                mensaje = "❌ Error en registro: ${task.exception?.message}"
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
                        Text("Registrar y Guardar Perfil")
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
            
            // Código de ejemplo
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "💻 Código clave:",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        shape = MaterialTheme.shapes.small
                    ) {
                        Text(
                            """
                            // 1. Crear usuario en Auth
                            auth.createUserWithEmailAndPassword(email, password)
                              .addOnCompleteListener { task ->
                                if (task.isSuccessful) {
                                  // 2. Obtener UID
                                  val userId = auth.currentUser?.uid
                                  
                                  // 3. Crear perfil
                                  val perfil = hashMapOf(
                                    "nombreCompleto" to nombre,
                                    "email" to email,
                                    "rol" to rol
                                  )
                                  
                                  // 4. Guardar en Firestore
                                  db.collection("perfiles")
                                    .document(userId!!)
                                    .set(perfil)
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
        }
    }
}