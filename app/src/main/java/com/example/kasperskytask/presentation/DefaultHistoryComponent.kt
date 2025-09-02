package com.example.kasperskytask.presentation

import com.arkivanov.decompose.ComponentContext
import com.example.kasperskytask.domain.entities.Word
import com.example.kasperskytask.presentation.states.HistoryState
import com.example.kasperskytask.presentation.states.SideEffectEvent
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow

class DefaultHistoryComponent(
    componentContext: ComponentContext,
    private val viewModel: HistoryViewModel
) : HistoryComponent, ComponentContext by componentContext {

    override val state: StateFlow<HistoryState> = viewModel.state

    override val event: SharedFlow<SideEffectEvent> = viewModel.events
    override fun onQueryChange(query: String) {
        viewModel.onQueryChange(query)
    }

    override fun toggleFavorite(word: Word) {
        viewModel.toggleFavorite(word)
    }

    override fun clearHistory() {
        viewModel.clearHistory()
    }

    override fun removeWordFromHistory(word: Word) {
        viewModel.removeWordFromHistory(word)
    }
}