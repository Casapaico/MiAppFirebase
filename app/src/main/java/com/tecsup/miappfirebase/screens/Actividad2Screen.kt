package com.tecsup.miappfirebase.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore
import com.tecsup.miappfirebase.models.Usuario

/**
 * ACTIVIDAD 2: FIRESTORE VS REALTIME DATABASE
 * Responde a la Pregunta 2 del laboratorio.
 * 
 * Esta pantalla explica las diferencias entre Firestore y Realtime Database.
 * Permite crear documentos en la colección "usuarios" de Firestore.
 * 
 * FUNCIONALIDAD:
 * - Explicación teórica de las diferencias
 * - Formulario para crear usuarios con nombre y edad
 * - Lista en tiempo real de todos los usuarios en Firestore
 * - Botón flotante para mostrar/ocultar formulario
 * 
 * USO: Se accede desde MenuPrincipalScreen al hacer clic en "2. Firestore vs Realtime DB"
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Actividad2Screen(navController: NavController) {
    var nombre by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var usuarios by remember { mutableStateOf<List<Usuario>>(emptyList()) }
    var mensaje by remember { mutableStateOf("") }
    var mostrarFormulario by remember { mutableStateOf(false) }
    
    val db = FirebaseFirestore.getInstance()
    
    // Escuchar cambios en tiempo real de la colección "usuarios"
    // addSnapshotListener actualiza automáticamente la lista cuando hay cambios
    LaunchedEffect(Unit) {
        db.collection("usuarios")
            .addSnapshotListener { snapshot, error ->
                if (error != null) return@addSnapshotListener
                
                if (snapshot != null) {
                    usuarios = snapshot.documents.mapNotNull { doc ->
                        Usuario(
                            id = doc.id,
                            nombre = doc.getString("nombre") ?: "",
                            edad = doc.getLong("edad")?.toInt() ?: 0
                        )
                    }
                }
            }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Actividad 2: Firestore") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        floatingActionButton = {
            // Botón flotante para mostrar/ocultar el formulario
            FloatingActionButton(
                onClick = { mostrarFormulario = !mostrarFormulario }
            ) {
                Icon(Icons.Default.Add, "Agregar usuario")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // Explicación teórica de las diferencias
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "📊 Firestore vs Realtime Database",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("• Estructura:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
                    Text("  - Firestore: Colecciones y documentos (NoSQL)", style = MaterialTheme.typography.bodySmall)
                    Text("  - Realtime: Árbol JSON simple", style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("• Consultas:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
                    Text("  - Firestore: Consultas compuestas y potentes", style = MaterialTheme.typography.bodySmall)
                    Text("  - Realtime: Consultas limitadas", style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("• Escalabilidad:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
                    Text("  - Firestore: Mejor para apps grandes", style = MaterialTheme.typography.bodySmall)
                    Text("  - Realtime: Mejor para datos simples", style = MaterialTheme.typography.bodySmall)
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Formulario para agregar usuario (se muestra al hacer clic en el FAB)
            if (mostrarFormulario) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.tertiaryContainer
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            "➕ Agregar Usuario a Firestore",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        OutlinedTextField(
                            value = nombre,
                            onValueChange = { nombre = it },
                            label = { Text("Nombre") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        OutlinedTextField(
                            value = edad,
                            onValueChange = { edad = it },
                            label = { Text("Edad") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Button(
                            onClick = {
                                if (nombre.isNotEmpty() && edad.isNotEmpty()) {
                                    // Crear documento en Firestore con los campos nombre y edad
                                    val usuario = hashMapOf(
                                        "nombre" to nombre,
                                        "edad" to (edad.toIntOrNull() ?: 0) as Any  // Cast explícito
                                    )
                                    
                                    // add() genera un ID automático para el documento
                                    db.collection("usuarios")
                                        .add(usuario)
                                        .addOnSuccessListener {
                                            mensaje = "✅ Usuario agregado exitosamente"
                                            nombre = ""
                                            edad = ""
                                            mostrarFormulario = false
                                        }
                                        .addOnFailureListener { e ->
                                            mensaje = "❌ Error: ${e.message}"
                                        }
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Guardar en Firestore")
                        }
                        
                        if (mensaje.isNotEmpty()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(mensaje, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
            }
            
            // Lista de usuarios obtenidos de Firestore
            Text(
                "👥 Usuarios en Firestore (${usuarios.size}):",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Si no hay usuarios, mostrar mensaje
            if (usuarios.isEmpty()) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("No hay usuarios. ¡Agrega el primero con el botón +!")
                    }
                }
            } else {
                // Mostrar lista de usuarios en tarjetas
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(usuarios) { usuario ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column {
                                    Text(
                                        usuario.nombre,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(
                                        "ID: ${usuario.id}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                    )
                                }
                                Surface(
                                    shape = MaterialTheme.shapes.medium,
                                    color = MaterialTheme.colorScheme.primaryContainer
                                ) {
                                    Text(
                                        "${usuario.edad} años",
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}