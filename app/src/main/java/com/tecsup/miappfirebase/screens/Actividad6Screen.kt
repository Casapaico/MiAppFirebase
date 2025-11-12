package com.tecsup.miappfirebase.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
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
 * ACTIVIDAD 6: LEER Y MOSTRAR DATOS DE FIRESTORE
 * Responde a la Pregunta 6 del laboratorio.
 * 
 * Esta pantalla lee y muestra todos los documentos de la colección "usuarios"
 * en una lista usando Jetpack Compose.
 * 
 * FUNCIONALIDAD:
 * - Leer colección "usuarios" de Firestore usando get()
 * - Escuchar cambios en tiempo real con addSnapshotListener()
 * - Mostrar usuarios en una LazyColumn (lista scrolleable)
 * - Indicador de carga mientras se obtienen datos
 * - Manejo de errores
 * - Botón para refrescar manualmente
 * 
 * MÉTODOS FIRESTORE:
 * - get(): Obtiene datos una sola vez
 * - addSnapshotListener(): Escucha cambios en tiempo real
 * 
 * USO: Se accede desde MenuPrincipalScreen al hacer clic en "6. Listar Usuarios"
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Actividad6Screen(navController: NavController) {
    var usuarios by remember { mutableStateOf<List<Usuario>>(emptyList()) }
    var cargando by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var contador by remember { mutableStateOf(0) }
    
    val db = FirebaseFirestore.getInstance()
    
    // Función para cargar usuarios
    fun cargarUsuarios() {
        cargando = true
        error = null
        
        // MÉTODO 1: get() - Obtiene datos una sola vez
        db.collection("usuarios")
            .get()
            .addOnSuccessListener { documents ->
                usuarios = documents.map { doc ->
                    Usuario(
                        id = doc.id,
                        nombre = doc.getString("nombre") ?: "Sin nombre",
                        edad = doc.getLong("edad")?.toInt() ?: 0
                    )
                }
                cargando = false
            }
            .addOnFailureListener { exception ->
                error = exception.message
                cargando = false
            }
    }
    
    // MeTODO 2: addSnapshotListener() - Escucha cambios en tiempo real
    // Se ejecuta automáticamente cuando cambia la colección
    LaunchedEffect(contador) {
        val listener = db.collection("usuarios")
            .addSnapshotListener { snapshot, e ->
                if (e != null) {
                    error = e.message
                    cargando = false
                    return@addSnapshotListener
                }
                
                if (snapshot != null) {
                    usuarios = snapshot.documents.mapNotNull { doc ->
                        Usuario(
                            id = doc.id,
                            nombre = doc.getString("nombre") ?: "Sin nombre",
                            edad = doc.getLong("edad")?.toInt() ?: 0
                        )
                    }
                    cargando = false
                }
            }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Actividad 6: Listar Usuarios") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Volver")
                    }
                },
                actions = {
                    // Botón para refrescar manualmente
                    IconButton(onClick = { 
                        contador++
                        cargarUsuarios()
                    }) {
                        Icon(Icons.Default.Refresh, "Refrescar")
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
                        "📖 Leer datos de Firestore",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Dos formas de leer datos:",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("• get(): Lee datos una sola vez", style = MaterialTheme.typography.bodySmall)
                    Text("• addSnapshotListener(): Actualiza en tiempo real", style = MaterialTheme.typography.bodySmall)
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Encabezado de la lista
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "👥 Usuarios (${usuarios.size})",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
                
                if (cargando) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Manejo de estados
            when {
                error != null -> {
                    // ESTADO: ERROR
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.errorContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "❌ Error al cargar datos",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.error
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                error ?: "Error desconocido",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(onClick = { cargarUsuarios() }) {
                                Text("Reintentar")
                            }
                        }
                    }
                }
                usuarios.isEmpty() && !cargando -> {
                    // ESTADO: VACÍO
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                "📭 No hay usuarios",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                "Ve a la Actividad 2 para agregar usuarios",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                            )
                        }
                    }
                }
                else -> {
                    // ESTADO: LISTA CON DATOS
                    // LazyColumn es como RecyclerView, eficiente para listas largas
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(usuarios) { usuario ->
                            TarjetaUsuario(usuario)
                        }
                    }
                }
            }
        }
    }
}

/**
 * Componente reutilizable para mostrar información de un usuario
 */
@Composable
fun TarjetaUsuario(usuario: Usuario) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                // Nombre del usuario
                Text(
                    text = usuario.nombre,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(4.dp))
                // ID del documento
                Text(
                    text = "ID: ${usuario.id}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                )
            }
            
            // Badge con la edad
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {
                Text(
                    text = "${usuario.edad} años",
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}