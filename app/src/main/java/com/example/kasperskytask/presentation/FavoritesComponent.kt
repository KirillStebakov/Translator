package com.example.kasperskytask.presentation

import com.example.kasperskytask.domain.entities.Word
import kotlinx.coroutines.flow.StateFlow

interface FavoritesComponent {
    val state: StateFlow<FavoritesState>
    fun removeFavorite(word: Word)
}