package com.tecsup.miappfirebase.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CloudUpload
import androidx.compose.material.icons.filled.Image
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.google.firebase.storage.FirebaseStorage
import java.util.UUID

/**
 * ACTIVIDAD 8: SUBIR IMAGEN A FIREBASE STORAGE
 * Responde a la Pregunta 8 del laboratorio.
 * 
 * Esta pantalla permite seleccionar una imagen del dispositivo,
 * subirla a Firebase Storage y mostrarla en la app.
 * 
 * FUNCIONALIDAD:
 * - Botón para seleccionar imagen de la galería
 * - Preview de la imagen seleccionada
 * - Subir imagen a Firebase Storage usando putFile()
 * - Obtener URL de descarga con downloadUrl
 * - Mostrar imagen desde Firebase usando la URL
 * - Indicador de progreso durante la carga
 * 
 * COMPONENTES:
 * - ActivityResultLauncher: Para seleccionar imagen
 * - Firebase Storage: Para almacenar archivos
 * - Coil: Para cargar imágenes desde URL
 * 
 * REQUISITOS:
 * - Permiso READ_MEDIA_IMAGES en AndroidManifest.xml
 * - Dependencia de Coil en build.gradle
 * - Firebase Storage habilitado en Firebase Console
 * 
 * USO: Se accede desde MenuPrincipalScreen al hacer clic en "8. Subir Imagen"
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Actividad8Screen(navController: NavController) {
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var imageUrl by remember { mutableStateOf<String?>(null) }
    var cargando by remember { mutableStateOf(false) }
    var progreso by remember { mutableStateOf(0) }
    var mensaje by remember { mutableStateOf("") }
    
    // Instancia de Firebase Storage
    val storage = FirebaseStorage.getInstance()
    val storageRef = storage.reference
    
    // Launcher para seleccionar imagen de la galería
    // Este launcher abre el selector de archivos del sistema
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        imageUri = uri
        mensaje = ""
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Actividad 8: Subir Imagen") },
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
                        "☁️ Firebase Storage",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        "Firebase Storage permite almacenar y servir archivos (imágenes, videos, documentos) de forma segura y escalable.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Pasos:", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
                    Text("1. Seleccionar imagen del dispositivo", style = MaterialTheme.typography.bodySmall)
                    Text("2. Crear referencia en Storage", style = MaterialTheme.typography.bodySmall)
                    Text("3. Subir con putFile()", style = MaterialTheme.typography.bodySmall)
                    Text("4. Obtener URL con downloadUrl", style = MaterialTheme.typography.bodySmall)
                    Text("5. Mostrar imagen con AsyncImage", style = MaterialTheme.typography.bodySmall)
                }
            }
            
            // Botón para seleccionar imagen
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "📸 Seleccionar y Subir Imagen",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Botón para abrir galería
                    Button(
                        onClick = { 
                            // Lanzar el selector de imágenes
                            // "image/*" filtra solo archivos de tipo imagen
                            launcher.launch("image/*")
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Image, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Seleccionar Imagen de Galería")
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Mostrar preview de imagen seleccionada
                    imageUri?.let { uri ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surfaceVariant
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    "Vista previa:",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                // AsyncImage de Coil carga imágenes de URI o URL
                                AsyncImage(
                                    model = uri,
                                    contentDescription = "Imagen seleccionada",
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(max = 300.dp)
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        // Botón para subir a Firebase
                        Button(
                            onClick = {
                                cargando = true
                                mensaje = ""
                                progreso = 0
                                
                                // Generar nombre único para la imagen usando UUID
                                val imageName = "images/${UUID.randomUUID()}.jpg"
                                
                                // Crear referencia en Firebase Storage
                                val imageRef = storageRef.child(imageName)
                                
                                // SUBIR IMAGEN usando putFile()
                                imageRef.putFile(uri)
                                    .addOnSuccessListener {
                                        // Archivo subido exitosamente
                                        // Ahora obtener la URL de descarga
                                        imageRef.downloadUrl.addOnSuccessListener { downloadUri ->
                                            imageUrl = downloadUri.toString()
                                            mensaje = "✅ Imagen subida exitosamente"
                                            cargando = false
                                            progreso = 100
                                        }
                                    }
                                    .addOnFailureListener { e ->
                                        // Error al subir
                                        mensaje = "❌ Error al subir: ${e.message}"
                                        cargando = false
                                    }
                                    .addOnProgressListener { taskSnapshot ->
                                        // Calcular progreso de subida
                                        val progress = (100.0 * taskSnapshot.bytesTransferred / taskSnapshot.totalByteCount)
                                        progreso = progress.toInt()
                                        mensaje = "⏳ Subiendo: $progreso%"
                                    }
                            },
                            enabled = !cargando,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            if (cargando) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = MaterialTheme.colorScheme.onPrimary
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                            }
                            Icon(Icons.Default.CloudUpload, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Subir a Firebase Storage")
                        }
                    }
                    
                    // Indicador de progreso
                    if (cargando && progreso > 0) {
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = progreso / 100f,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    
                    // Mensaje de estado
                    if (mensaje.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(8.dp))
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
            
            // Mostrar imagen desde Firebase Storage
            imageUrl?.let { url ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "🔗 Imagen desde Firebase:",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        // Mostrar URL (acortada)
                        Surface(
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            shape = MaterialTheme.shapes.small
                        ) {
                            Text(
                                url.take(60) + "...",
                                modifier = Modifier.padding(8.dp),
                                style = MaterialTheme.typography.bodySmall,
                                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        // AsyncImage carga la imagen desde la URL de Firebase
                        AsyncImage(
                            model = url,
                            contentDescription = "Imagen desde Firebase",
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 300.dp)
                        )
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
                            // 1. Crear referencia
                            val storageRef = FirebaseStorage.getInstance().reference
                            val imageRef = storageRef.child("images/${"$"}{UUID.randomUUID()}.jpg")
                            
                            // 2. Subir archivo
                            imageRef.putFile(imageUri)
                              .addOnSuccessListener {
                                // 3. Obtener URL
                                imageRef.downloadUrl.addOnSuccessListener { url ->
                                  // 4. Usar URL para mostrar imagen
                                  imageUrl = url.toString()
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
            
            // Nota sobre permisos
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        "⚠️ Requisitos:",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "• Agregar dependencia: implementation(\"io.coil-kt:coil-compose:2.5.0\")",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                    Text(
                        "• Habilitar Firebase Storage en Firebase Console",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                    Text(
                        "• Configurar reglas de seguridad en Storage",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onErrorContainer
                    )
                }
            }
        }
    }
}