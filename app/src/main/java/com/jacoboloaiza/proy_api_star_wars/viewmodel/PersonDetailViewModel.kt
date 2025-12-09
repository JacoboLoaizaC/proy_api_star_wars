package com.example.proy_api_star_wars.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proy_api_star_wars.data.model.Film
import com.example.proy_api_star_wars.data.model.Person
import com.example.proy_api_star_wars.data.repository.StarWarsRepository
import com.example.proy_api_star_wars.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PersonDetailViewModel(private val repo: StarWarsRepository = StarWarsRepository()) : ViewModel() {

    private val _personState = MutableStateFlow<NetworkResult<Person>>(NetworkResult.Loading)
    val personState: StateFlow<NetworkResult<Person>> = _personState

    private val _filmsState = MutableStateFlow<NetworkResult<List<Film>>>(NetworkResult.Loading)
    val filmsState: StateFlow<NetworkResult<List<Film>>> = _filmsState

    fun fetchPerson(id: Int) {
        viewModelScope.launch {
            _personState.value = NetworkResult.Loading
            try {
                val p = repo.fetchPersonById(id)
                _personState.value = NetworkResult.Success(p)

                val films = p.films.mapNotNull { filmUrl ->
                    val id = filmUrl.trimEnd('/').split('/').last().toIntOrNull()
                    id?.let { repo.fetchFilmById(it) }
                }
                _filmsState.value = NetworkResult.Success(films)
            } catch (e: Exception) {
                _personState.value = NetworkResult.Error(e.localizedMessage ?: "Error")
                _filmsState.value = NetworkResult.Error(e.localizedMessage ?: "Error")
            }
        }
    }
}
