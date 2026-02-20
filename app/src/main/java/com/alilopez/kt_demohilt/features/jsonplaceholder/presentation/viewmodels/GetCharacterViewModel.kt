package com.alilopez.kt_demohilt.features.jsonplaceholder.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alilopez.kt_demohilt.features.jsonplaceholder.domain.usescases.GetCharacterUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import com.alilopez.demo.features.jsonplaceholder.presentation.screens.GetCharactersUIState

@HiltViewModel
class CharactersViewModel @Inject constructor(
    private val GetCharacterUseCase: GetCharacterUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(GetCharactersUIState())
    val uiState = _uiState.asStateFlow()

    init {
        LoadCharacters()
    }

    private fun LoadCharacters(){
        _uiState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            val result = GetCharacterUseCase()
            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { list ->
                        currentState.copy(isLoading = false, chars = list)
                    },
                    onFailure = { error ->
                        currentState.copy(isLoading = false, error = error.message)
                    }
                )
            }
        }
    }
}