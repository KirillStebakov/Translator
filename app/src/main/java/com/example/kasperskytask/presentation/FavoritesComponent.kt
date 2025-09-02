package com.example.kasperskytask.presentation

import com.example.kasperskytask.domain.entities.Word
import com.example.kasperskytask.presentation.states.FavoritesState
import kotlinx.coroutines.flow.StateFlow

interface FavoritesComponent {
    val state: StateFlow<FavoritesState>
    fun removeFavorite(word: Word)
}