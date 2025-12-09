package com.example.proy_api_star_wars.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "STAR WARS UNIVERSE EXPLORER")
        Button(onClick = { onNavigate("people") }, modifier = Modifier.padding(top = 12.dp)) { Text("PERSONAJES") }
        Button(onClick = { onNavigate("films") }, modifier = Modifier.padding(top = 8.dp)) { Text("PELÍCULAS") }
        Button(onClick = { onNavigate("planets") }, modifier = Modifier.padding(top = 8.dp)) { Text("PLANETAS") }
        Button(onClick = { onNavigate("starships") }, modifier = Modifier.padding(top = 8.dp)) { Text("NAVES / VEHÍCULOS") }
    }
}