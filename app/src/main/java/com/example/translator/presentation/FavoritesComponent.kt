package com.example.translator.presentation

import com.example.translator.domain.entities.Word
import com.example.translator.presentation.states.FavoritesState
import kotlinx.coroutines.flow.StateFlow

interface FavoritesComponent {
    val state: StateFlow<FavoritesState>
    fun removeFavorite(word: Word)
}