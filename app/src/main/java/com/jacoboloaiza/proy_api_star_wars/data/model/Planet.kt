package com.example.proy_api_star_wars.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Planet(
    val name: String,
    val climate: String,
    val population: String,
    val url: String
)
