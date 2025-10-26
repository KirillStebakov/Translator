package com.example.translator.presentation

import com.arkivanov.decompose.ComponentContext
import com.example.translator.domain.entities.Word
import com.example.translator.presentation.states.HistoryState
import com.example.translator.presentation.states.SideEffectEvent
import io.reactivex.Observable

class DefaultHistoryComponent(
    componentContext: ComponentContext,
    private val viewModel: HistoryViewModel
) : HistoryComponent, ComponentContext by componentContext {

    override val state: Observable<HistoryState> = viewModel.state

    override val event: Observable<SideEffectEvent> = viewModel.events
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