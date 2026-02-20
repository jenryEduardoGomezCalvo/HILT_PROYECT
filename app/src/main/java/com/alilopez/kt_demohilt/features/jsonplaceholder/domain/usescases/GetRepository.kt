package com.alilopez.kt_demohilt.features.jsonplaceholder.domain.usescases
import com.alilopez.demo.features.jsonplaceholder.domain.repositories.ServicesRepository
import com.alilopez.kt_demohilt.features.jsonplaceholder.domain.entities.Characters
import javax.inject.Inject

class GetCharacterUseCase @Inject constructor(
    private val repository: ServicesRepository
) {
    suspend operator fun invoke(): Result<List<Characters>> {
        return try {
            val characters = repository.GetCharacters()
            val filtered = characters.filter { it.name.isNotBlank() }

            if (filtered.isEmpty()) {
                Result.failure(Exception("No se encontraron personajes válidos"))
            } else {
                Result.success(filtered)
            }
        } catch (e: Exception) {
            Result.failure(e)  // ✅ esto sí es un Result
        }
    }
}