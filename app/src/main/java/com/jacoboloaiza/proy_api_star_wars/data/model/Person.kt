package com.example.proy_api_star_wars.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Person(
    val name: String,
    val height: String,
    val mass: String,
    val gender: String,
    @SerialName("homeworld") val homeworldUrl: String,
    val films: List<String> = emptyList(),
    val url: String
)
