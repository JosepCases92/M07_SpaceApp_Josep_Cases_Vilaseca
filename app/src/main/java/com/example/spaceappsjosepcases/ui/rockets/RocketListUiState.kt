package com.example.spaceappsjosepcases.ui.rockets

import com.example.spaceappsjosepcases.data.local.RocketEntity

data class RocketListUiState(
    val isLoading: Boolean = false,
    val rockets: List<RocketEntity> = emptyList(),
    val error: String? = null
)
