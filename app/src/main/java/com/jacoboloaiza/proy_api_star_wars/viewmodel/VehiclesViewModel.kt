package com.example.proy_api_star_wars.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proy_api_star_wars.data.model.Vehicle
import com.example.proy_api_star_wars.data.repository.StarWarsRepository
import com.example.proy_api_star_wars.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class VehiclesViewModel(private val repo: StarWarsRepository = StarWarsRepository()) : ViewModel() {
    private val _state = MutableStateFlow<NetworkResult<List<Vehicle>>>(NetworkResult.Loading)
    val state: StateFlow<NetworkResult<List<Vehicle>>> = _state

    init { fetchVehicles() }

    fun fetchVehicles(page: Int = 1) {
        viewModelScope.launch {
            _state.value = NetworkResult.Loading
            try {
                val resp = repo.fetchVehicles(page)
                _state.value = NetworkResult.Success(resp.results)
            } catch (e: Exception) {
                _state.value = NetworkResult.Error(e.localizedMessage ?: "Error")
            }
        }
    }
}