package com.alilopez.kt_demohilt.features.jsonplaceholder.domain.entities

data class Characters(
    val id: Int,
    val name: String,
    val status: String,       // "Alive", "Dead", "unknown"
    val species: String,
    val type: String,
    val gender: String,       // "Female", "Male", "Genderless", "unknown"
    val origin: String,
    val location: String,
    val image: String,
    val episode: List<String>,
    val url: String,
    val created: String
)

data class Location(
    val name: String,
    val url: String
)