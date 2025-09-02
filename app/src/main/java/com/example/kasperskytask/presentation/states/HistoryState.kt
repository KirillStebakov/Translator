package com.example.kasperskytask.presentation.states

import com.example.kasperskytask.domain.entities.Word

data class HistoryState(
    val history: List<Word> = emptyList(),
    val isLoading: Boolean = false
)