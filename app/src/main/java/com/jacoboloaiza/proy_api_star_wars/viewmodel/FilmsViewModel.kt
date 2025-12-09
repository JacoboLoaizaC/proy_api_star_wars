package com.example.proy_api_star_wars.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proy_api_star_wars.data.model.Film
import com.example.proy_api_star_wars.data.repository.StarWarsRepository
import com.example.proy_api_star_wars.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FilmsViewModel(private val repo: StarWarsRepository = StarWarsRepository()) : ViewModel() {
    private val _state = MutableStateFlow<NetworkResult<List<Film>>>(NetworkResult.Loading)
    val state: StateFlow<NetworkResult<List<Film>>> = _state

    init { fetchFilms() }

    fun fetchFilms() {
        viewModelScope.launch {
            _state.value = NetworkResult.Loading
            try {
                val resp = repo.fetchFilms()
                _state.value = NetworkResult.Success(resp.results)
            } catch (e: Exception) {
                _state.value = NetworkResult.Error(e.localizedMessage ?: "Error")
            }
        }
    }
}
