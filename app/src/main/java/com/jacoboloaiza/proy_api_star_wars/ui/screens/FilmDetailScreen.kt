package com.example.proy_api_star_wars.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.proy_api_star_wars.data.repository.StarWarsRepository
import com.example.proy_api_star_wars.utils.NetworkResult


@Composable
fun FilmDetailScreen(filmId: Int) {

    val repo = StarWarsRepository()
    var state by remember {
        mutableStateOf<NetworkResult<com.example.proy_api_star_wars.data.model.Film>>(NetworkResult.Loading)
    }

    LaunchedEffect(filmId) {
        try {
            val film = repo.fetchFilmById(filmId)
            state = NetworkResult.Success(film)
        } catch (e: Exception) {
            state = NetworkResult.Error(e.localizedMessage ?: "Error desconocido")
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {
        when (state) {
            is NetworkResult.Loading -> Text("Cargando película...")
            is NetworkResult.Error -> Text("Error: ${(state as NetworkResult.Error).message}")
            is NetworkResult.Success -> {
                val f = (state as NetworkResult.Success<com.example.proy_api_star_wars.data.model.Film>).data
                Text(text = f.title)
                Text(text = "Director: ${f.director}")
                Text(text = "Productor: ${f.producer}")
                Text(text = "Release: ${f.release_date}")
                Text(text = "\nOpening:\n${f.opening_crawl}")
            }
        }
    }
}
