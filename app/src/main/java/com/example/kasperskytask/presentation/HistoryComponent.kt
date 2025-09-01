package com.example.kasperskytask.presentation

import com.example.kasperskytask.domain.entities.Word
import kotlinx.coroutines.flow.StateFlow

interface HistoryComponent {
    val state: StateFlow<HistoryState>

    fun onQueryChange(query: String)

    fun toggleFavorite(word: Word)

    fun clearHistory()

    fun removeWordFromHistory(word: Word)
}