package com.alilopez.demo.features.jsonplaceholder.data.repositories

import android.util.Log
import com.alilopez.demo.features.jsonplaceholder.data.datasources.remote.mapper.toDomain
import com.alilopez.demo.features.jsonplaceholder.domain.entities.Posts
import com.alilopez.demo.features.jsonplaceholder.domain.repositories.ServicesRepository
import com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.api.JsonPlaceHolderApi
import com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.api.RickAndMortyApi
import com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.mapper.toDomain
import com.alilopez.kt_demohilt.features.jsonplaceholder.domain.entities.Characters
import javax.inject.Inject


class ServicesRepositoryImpl @Inject constructor(
        private val api: JsonPlaceHolderApi,
    private val api_rick_and_morty : RickAndMortyApi
) : ServicesRepository {

    override suspend fun getPosts(): List<Posts> {
        val response = api.getPosts()
        Log.d("JsonPlaceHolder",response.toString())
        return response.map { it.toDomain() }
    }

    override suspend fun GetCharacters(): List<Characters> {
       val response = api_rick_and_morty.GetCharacters()
        Log.d("JsonPlaceHolder",response.toString())
        return response.results?.map { it.toDomain() } ?: emptyList()
    }
}