package com.safenumber.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                SafeNumberApp()
            }
        }
    }
}

@Composable
fun SafeNumberApp() {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Reportar", "Lista Negra", "Backend")

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, title ->
                    NavigationBarItem(
                        icon = { /* You can add icons here later */ },
                        label = { Text(title) },
                        selected = selectedTab == index,
                        onClick = { selectedTab = index }
                    )
                }
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues)) {
            when (selectedTab) {
                0 -> ReportScreen()
                1 -> BlacklistScreen()
                2 -> BackendAnalysisScreen()
            }
        }
    }
}

@Composable
fun ReportScreen() {
    var phoneNumber by remember { mutableStateOf("") }
    var reason by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Reportar Número de Spam", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))
        
        OutlinedTextField(
            value = phoneNumber,
            onValueChange = { phoneNumber = it },
            label = { Text("Número de Teléfono") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        OutlinedTextField(
            value = reason,
            onValueChange = { reason = it },
            label = { Text("Motivo (ej. Extorsión, Telemarketing)") },
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(
            onClick = { /* TODO: Guardar en DB local y subir al backend */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Enviar Reporte")
        }
    }
}

@Composable
fun BlacklistScreen() {
    // Ejemplo de lista estática de momento
    val blockedNumbers = listOf("+57 300 123 4567", "+52 55 1234 5678", "+34 600 123 456")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Números Bloqueados", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(blockedNumbers) { number ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Text(
                        text = number,
                        modifier = Modifier.padding(16.dp),
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
fun BackendAnalysisScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Análisis y Conexión Backend", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            text = "Estado: Desconectado",
            color = MaterialTheme.colorScheme.error,
            fontSize = 18.sp
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Button(
            onClick = { /* TODO: Hacer ping al backend o descargar base de datos */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Sincronizar con el Servidor")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { /* TODO: Consultar un número en tiempo real */ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Analizar un número manualmente")
        }
    }
}
