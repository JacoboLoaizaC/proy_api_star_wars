package com.example.proy_api_star_wars.ui.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.proy_api_star_wars.ui.components.SimpleItemCard
import com.example.proy_api_star_wars.utils.NetworkResult
import com.example.proy_api_star_wars.viewmodel.VehiclesViewModel

@Composable
fun VehiclesScreen(vm: VehiclesViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        when (state) {
            is NetworkResult.Loading -> Text("Cargando...")
            is NetworkResult.Error -> Text("Error: ${(state as NetworkResult.Error).message}")
            is NetworkResult.Success -> {
                LazyColumn { items((state as NetworkResult.Success<List<com.example.proy_api_star_wars.data.model.Vehicle>>).data) { v ->
                    SimpleItemCard(title = v.name, subtitle = v.model) {}
                } }
            }
        }
    }
}
