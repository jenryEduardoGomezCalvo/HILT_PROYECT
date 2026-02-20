package com.alilopez.demo.features.jsonplaceholder.presentation.screens

import com.alilopez.demo.features.jsonplaceholder.domain.entities.Posts
import com.alilopez.kt_demohilt.features.jsonplaceholder.domain.entities.Characters

data class PostsUIState (
    val isLoading: Boolean = false,
    val posts: List<Posts> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
    )

data class GetCharactersUIState (
    val isLoading: Boolean = false,
    val chars: List<Characters> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
)