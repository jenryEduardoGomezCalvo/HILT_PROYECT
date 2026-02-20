package com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.models

// Respuesta paginada completa
data class CharacterDto(
    val info: InfoDto,
    val results: List<CharacterItemDto>?=null
)

// Info de paginación
data class InfoDto(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)

// Cada personaje individual
data class CharacterItemDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val type: String,
    val gender: String,
    val origin: LocationDto,
    val location: LocationDto,
    val image: String,
    val episode: List<String>,
    val url: String,
    val created: String
)

// Ubicación
data class LocationDto(
    val name: String,
    val url: String
)