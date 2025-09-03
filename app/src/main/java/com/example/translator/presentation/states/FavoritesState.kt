package com.example.translator.presentation.states

import com.example.translator.domain.entities.Word

data class FavoritesState(
    val favorites: List<Word> = emptyList()
)