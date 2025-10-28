package com.example.seguridadapp.vistas


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Security
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Mis dispositivos",
                        color = Color(0xFF1B998B) // Verde personalizado
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFFEEEEEE), // Fondo claro
                    titleContentColor = Color.Black
                )
            )
        },
        bottomBar = {
            BarraInferiorMaterial3(navController)
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(Color(0xFFF5F5F5)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = { /* Acción personalizada */ },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1976D2)),
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth(0.75f)
                    .height(48.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Registrar dispositivo", color = Color.White)
            }
        }
    }
}

// 📱 Barra inferior con Material3
@Composable
fun BarraInferiorMaterial3(navController1: NavController) {
    val opciones = listOf("Inicio", "Alertas", "Perfil")
    var seleccion by remember { mutableStateOf(0) }

    NavigationBar(containerColor = Color.White) {
        opciones.forEachIndexed { index, etiqueta ->
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = when (index) {
                            0 -> Icons.Default.Home
                            1 -> Icons.Default.Security
                            else -> Icons.Default.Person
                        },
                        contentDescription = etiqueta
                    )
                },
                label = { Text(etiqueta, fontSize = 11.sp) },
                selected = seleccion == index,
                onClick = {
                    seleccion = index
                    when (index) {
                        0 -> navController1.navigate("Inicio")
                        1 -> navController1.navigate("Historial")
                        2 -> navController1.navigate("Perfil")
                    }
                }
            )
        }
    }
}



