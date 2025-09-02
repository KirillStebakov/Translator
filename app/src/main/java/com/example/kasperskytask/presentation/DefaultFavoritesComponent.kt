package com.example.kasperskytask.presentation

import com.arkivanov.decompose.ComponentContext
import com.example.kasperskytask.domain.entities.Word
import com.example.kasperskytask.presentation.states.FavoritesState
import kotlinx.coroutines.flow.StateFlow

class DefaultFavoritesComponent(
    componentContext: ComponentContext,
    private val viewModel: FavoritesViewModel
) : FavoritesComponent, ComponentContext by componentContext {

    override val state: StateFlow<FavoritesState> = viewModel.state
    override fun removeFavorite(word: Word) = viewModel.removeFavorite(word)
}