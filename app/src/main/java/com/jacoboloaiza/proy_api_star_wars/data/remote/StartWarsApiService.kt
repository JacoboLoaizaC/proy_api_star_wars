package com.example.proy_api_star_wars.data.remote

import com.example.proy_api_star_wars.data.model.*
import kotlinx.serialization.Serializable // 💡 NUEVO IMPORT
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

// 💡 AÑADE ESTA ANOTACIÓN
@Serializable
data class PagedResponse<T>(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<T>
)

interface StarWarsApiService {

    @GET("people/")
    suspend fun getPeople(@Query("page") page: Int = 1): PagedResponse<Person>

    @GET("people/{id}/")
    suspend fun getPerson(@Path("id") id: Int): Person

    @GET("films/")
    suspend fun getFilms(): PagedResponse<Film>

    @GET("films/{id}/")
    suspend fun getFilm(@Path("id") id: Int): Film

    @GET("planets/")
    suspend fun getPlanets(@Query("page") page: Int = 1): PagedResponse<Planet>

    @GET("starships/")
    suspend fun getStarships(@Query("page") page: Int = 1): PagedResponse<Starship>

    @GET("vehicles/")
    suspend fun getVehicles(@Query("page") page: Int = 1): PagedResponse<Vehicle>
}