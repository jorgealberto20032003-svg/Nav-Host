package com.example.navhost.screens


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.TextButton
import androidx.compose.ui.unit.dp


@Composable
fun ProfileScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("ESTÁS EN: Profile")


        // BOTÓN 1: IR A LA SIGUIENTE (Ejemplo: Profile)
        Button(
            onClick = { navController.navigate("settings") },
        ) {
            Text("Ir a Settings")
        }

        // BOTÓN 3: CERRAR SESIÓN / VOLVER AL LOGIN
        TextButton(
            onClick = {
                navController.navigate("home") {
                    popUpTo(0) { inclusive = true }
                }
            },
        ) {
            Text("Regresar")
        }
    }
}