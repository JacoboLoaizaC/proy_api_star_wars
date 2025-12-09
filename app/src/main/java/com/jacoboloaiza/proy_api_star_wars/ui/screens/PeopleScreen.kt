package com.example.proy_api_star_wars.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.proy_api_star_wars.ui.components.SimpleItemCard
import com.example.proy_api_star_wars.utils.NetworkResult
import com.example.proy_api_star_wars.viewmodel.PeopleViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PeopleScreen(onNavigateToDetail: (Int) -> Unit, vm: PeopleViewModel = viewModel()) {
    val state by vm.peopleState.collectAsState()
    var query by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        OutlinedTextField(value = query, onValueChange = {
            query = it
            vm.search(it)
        }, label = { Text("Buscar personaje") })

        when (state) {
            is NetworkResult.Loading -> Text(text = "Cargando...")
            is NetworkResult.Error -> Text(text = "Error: ${(state as NetworkResult.Error).message}")
            is NetworkResult.Success -> {
                LazyColumn {
                    items((state as NetworkResult.Success<List<com.example.proy_api_star_wars.data.model.Person>>).data) { person ->
                        val id = person.url.trimEnd('/').split('/').last().toIntOrNull() ?: 1
                        SimpleItemCard(title = person.name, subtitle = "Gender: ${person.gender}") { onNavigateToDetail(id) }
                    }
                }
            }
        }
    }
}