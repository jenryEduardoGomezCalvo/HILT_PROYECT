package com.alilopez.demo.features.jsonplaceholder.domain.repositories

import com.alilopez.demo.features.jsonplaceholder.domain.entities.Posts
import com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.models.CharacterDto
import com.alilopez.kt_demohilt.features.jsonplaceholder.domain.entities.Characters

interface ServicesRepository {
        suspend fun getPosts(): List<Posts>
        suspend fun GetCharacters(): List<Characters>
}