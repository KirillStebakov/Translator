package com.example.translator.presentation.states

import com.example.translator.domain.entities.Word

data class HistoryState(
    val history: List<Word> = emptyList(),
    val isLoading: Boolean = false
)