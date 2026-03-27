package com.mam.proyecto

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
// Colores
val Negro = Color(0xFF0D0D0D)
val Tarjeta = Color(0xFF1A1A1A)
val Dorado = Color(0xFFDBB42C)

@Composable
fun App() {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope() // CoroutineScope para llamadas suspend

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Negro),
            contentAlignment = Alignment.Center
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = Tarjeta),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(30.dp)
            ) {
                Column(
                    modifier = Modifier.padding(25.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Iniciar Sesión",
                        color = Dorado,
                        style = MaterialTheme.typography.headlineMedium
                    )

                    TextField(
                        value = username,
                        onValueChange = { username = it },
                        label = { Text("Usuario") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    TextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Contraseña") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Button(
                        onClick = {
                            scope.launch {
                                try {
                                    // Llamada suspend dentro de la coroutine
                                    result = login(User(username, password))
                                } catch (e: Exception) {
                                    result = "Error: ${e.localizedMessage}"
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Dorado),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = "Iniciar sesión", color = Color.Black)
                    }

                    Text(
                        text = result,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {
    App()
}