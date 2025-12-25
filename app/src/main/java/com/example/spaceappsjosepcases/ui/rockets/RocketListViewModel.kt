package com.example.spaceappsjosepcases.ui.rockets

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spaceappsjosepcases.data.repository.RocketRepository
import kotlinx.coroutines.launch

class RocketListViewModel(
    private val repository: RocketRepository
) : ViewModel() {

    var uiState = mutableStateOf(RocketListUiState())
        private set

    private var hasLoadedOnce = false

    init {
        loadRockets()
    }

    fun loadRockets() {
        uiState.value = uiState.value.copy(
            isLoading = true,
            error = null
        )

        viewModelScope.launch {

            val rockets = repository.getRockets()
            if (rockets.isEmpty() && !hasLoadedOnce) {
                uiState.value = uiState.value.copy(
                    isLoading = false,
                    error = "Error al cargar. Verifica tu conexion"
                )
                return@launch
            }
            hasLoadedOnce = true
            uiState.value = uiState.value.copy(
                isLoading = false,
                rockets = rockets,
                error = null
            )
        }
    }
}
