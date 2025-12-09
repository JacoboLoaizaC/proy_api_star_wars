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
import com.example.proy_api_star_wars.viewmodel.FilmsViewModel

@Composable
fun FilmsScreen(onNavigateToDetail: (Int) -> Unit, vm: FilmsViewModel = viewModel()) {
    val state by vm.state.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        when (state) {
            is NetworkResult.Loading -> Text("Cargando...")
            is NetworkResult.Error -> Text("Error: ${(state as NetworkResult.Error).message}")
            is NetworkResult.Success -> {
                LazyColumn {
                    items((state as NetworkResult.Success<List<com.example.proy_api_star_wars.data.model.Film>>).data) { film ->
                        val id = film.url.trimEnd('/').split('/').last().toIntOrNull() ?: 1
                        SimpleItemCard(title = film.title, subtitle = "Episode ${film.episode_id}") { onNavigateToDetail(id) }
                    }
                }
            }
        }
    }
}