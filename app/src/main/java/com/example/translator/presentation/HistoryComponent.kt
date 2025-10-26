package com.example.translator.presentation

import com.example.translator.domain.entities.Word
import com.example.translator.presentation.states.HistoryState
import com.example.translator.presentation.states.SideEffectEvent
import io.reactivex.Observable

interface HistoryComponent {
    val state: Observable<HistoryState>

    val event: Observable<SideEffectEvent>

    fun onQueryChange(query: String)

    fun toggleFavorite(word: Word)

    fun clearHistory()

    fun removeWordFromHistory(word: Word)
}