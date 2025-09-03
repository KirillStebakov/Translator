package com.example.translator.presentation

import com.example.translator.domain.entities.Word
import com.example.translator.presentation.states.HistoryState
import com.example.translator.presentation.states.SideEffectEvent
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

interface HistoryComponent {
    val state: StateFlow<HistoryState>

    val event: SharedFlow<SideEffectEvent>

    fun onQueryChange(query: String)

    fun toggleFavorite(word: Word)

    fun clearHistory()

    fun removeWordFromHistory(word: Word)
}