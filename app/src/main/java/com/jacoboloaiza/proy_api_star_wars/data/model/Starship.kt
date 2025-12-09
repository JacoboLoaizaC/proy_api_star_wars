package com.example.proy_api_star_wars.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Starship(
    val name: String,
    val model: String,
    val manufacturer: String,
    val url: String
)
