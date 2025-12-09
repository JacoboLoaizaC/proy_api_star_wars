package com.example.proy_api_star_wars.data.repository

import com.example.proy_api_star_wars.data.model.*
import com.example.proy_api_star_wars.data.remote.ApiInstance
import com.example.proy_api_star_wars.data.remote.PagedResponse
import com.example.proy_api_star_wars.data.remote.StarWarsApiService

class StarWarsRepository(
    private val api: StarWarsApiService = ApiInstance.apiService
) {
    suspend fun fetchPeople(page: Int = 1): PagedResponse<Person> =
        api.getPeople(page)

    suspend fun fetchPersonById(id: Int): Person =
        api.getPerson(id)

    suspend fun fetchFilms(): PagedResponse<Film> =
        api.getFilms()

    suspend fun fetchFilmById(id: Int): Film =
        api.getFilm(id)

    suspend fun fetchPlanets(page: Int = 1): PagedResponse<Planet> =
        api.getPlanets(page)

    suspend fun fetchStarships(page: Int): PagedResponse<Starship> =
        api.getStarships(page)

    suspend fun fetchVehicles(page: Int): PagedResponse<Vehicle> =
        api.getVehicles(page)
}
