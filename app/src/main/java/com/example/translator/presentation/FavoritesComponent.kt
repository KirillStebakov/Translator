package com.example.translator.presentation

import com.example.translator.domain.entities.Word
import com.example.translator.presentation.states.FavoritesState
import io.reactivex.Observable

interface FavoritesComponent {
    val state: Observable<FavoritesState>
    fun removeFavorite(word: Word)
}