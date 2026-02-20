package com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.api

import com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.models.CharacterDto
import com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.models.CharacterItemDto
import retrofit2.http.GET

interface RickAndMortyApi {
    @GET("character")
    suspend fun GetCharacters(): CharacterDto
}