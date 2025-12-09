package com.example.proy_api_star_wars.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.proy_api_star_wars.utils.NetworkResult
import com.example.proy_api_star_wars.viewmodel.PersonDetailViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PersonDetailScreen(personId: Int, vm: PersonDetailViewModel = viewModel()) {
    val personState by vm.personState.collectAsState()
    val filmsState by vm.filmsState.collectAsState()

    LaunchedEffect(personId) { vm.fetchPerson(personId) }

    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        when (personState) {
            is NetworkResult.Loading -> Text("Cargando personaje...")
            is NetworkResult.Error -> Text("Error: ${(personState as NetworkResult.Error).message}")
            is NetworkResult.Success -> {
                val p = (personState as NetworkResult.Success<*>).data as com.example.proy_api_star_wars.data.model.Person
                Text(text = p.name)
                Text(text = "Altura: ${p.height}")
                Text(text = "Peso: ${p.mass}")
                Text(text = "Genero: ${p.gender}")
                Text(text = "Planeta natal: ${p.homeworldUrl}")

                Text(text = "PELÍCULAS:")
                when (filmsState) {
                    is NetworkResult.Loading -> Text("Cargando películas...")
                    is NetworkResult.Error -> Text("Error al cargar películas")
                    is NetworkResult.Success -> {
                        val films = (filmsState as NetworkResult.Success<List<com.example.proy_api_star_wars.data.model.Film>>).data
                        films.forEach { Text(it.title) }
                    }
                }
            }
        }
    }
}