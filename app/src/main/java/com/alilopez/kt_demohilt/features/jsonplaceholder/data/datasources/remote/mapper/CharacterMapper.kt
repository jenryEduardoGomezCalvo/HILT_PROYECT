package com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.mapper

import com.alilopez.kt_demohilt.features.jsonplaceholder.data.datasources.remote.models.CharacterItemDto
import com.alilopez.kt_demohilt.features.jsonplaceholder.domain.entities.Characters


fun CharacterItemDto.toDomain(): Characters{
    return Characters(
        id = this.id,
        name = this.name,
        status = this.status,
        species = this.species,
        type = this.type,
        gender = this.gender,
        origin = this.origin.name,
        location = this.location.name,
        image = this.image,
        episode = this.episode,
        url = this.url,
        created = this.created
    )
}