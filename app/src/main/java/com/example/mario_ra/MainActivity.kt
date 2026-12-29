package com.example.mario_ra

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "home") {
                    composable("home") { HomeScreen(navController) }
                    composable("second/{texto}") { backStackEntry ->
                        val texto = backStackEntry.arguments?.getString("texto") ?: ""
                        SecondScreen(texto)
                    }
                }
            }
        }
    }
}

@Composable
fun HomeScreen(navController: NavController) {
    var input by remember { mutableStateOf("") }
    var mensaje by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Tu Nombre Aquí", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "Imagen",
            modifier = Modifier.size(96.dp)
        )
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Escribe algo") }
        )
        Spacer(Modifier.height(8.dp))
        Button(onClick = { mensaje = "Ingresaste: $input" }) {
            Text("Mostrar")
        }
        Spacer(Modifier.height(8.dp))
        Text(mensaje)
        Spacer(Modifier.height(16.dp))
        Button(onClick = { navController.navigate("second/$input") }) {
            Text("Ir a segunda pantalla")
        }
    }
}

@Composable
fun SecondScreen(texto: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Segunda pantalla", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        Text("Texto recibido: $texto")
    }
}
