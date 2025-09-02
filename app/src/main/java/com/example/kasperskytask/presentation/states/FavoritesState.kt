package com.example.kasperskytask.presentation.states

import com.example.kasperskytask.domain.entities.Word

data class FavoritesState(
    val favorites: List<Word> = emptyList()
)