package com.example.proy_api_star_wars.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proy_api_star_wars.data.model.Person
import com.example.proy_api_star_wars.data.repository.StarWarsRepository
import com.example.proy_api_star_wars.utils.NetworkResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PeopleViewModel(private val repo: StarWarsRepository = StarWarsRepository()) : ViewModel() {

    private val _peopleState = MutableStateFlow<NetworkResult<List<Person>>>(NetworkResult.Loading)
    val peopleState: StateFlow<NetworkResult<List<Person>>> = _peopleState

    private var allPeopleCache: MutableList<Person> = mutableListOf()

    init { fetchPeople() }

    fun fetchPeople(page: Int = 1) {
        viewModelScope.launch {
            _peopleState.value = NetworkResult.Loading
            try {
                val resp = repo.fetchPeople(page)
                if (page == 1) allPeopleCache.clear()
                allPeopleCache.addAll(resp.results)
                _peopleState.value = NetworkResult.Success(allPeopleCache.toList())
            } catch (e: Exception) {
                _peopleState.value = NetworkResult.Error(e.localizedMessage ?: "Error desconocido")
            }
        }
    }

    fun search(query: String) {
        val filtered = if (query.isBlank()) allPeopleCache else allPeopleCache.filter { it.name.contains(query, ignoreCase = true) }
        _peopleState.value = NetworkResult.Success(filtered)
    }
}
