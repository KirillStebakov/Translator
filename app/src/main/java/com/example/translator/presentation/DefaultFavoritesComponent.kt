package com.example.translator.presentation

import com.arkivanov.decompose.ComponentContext
import com.example.translator.domain.entities.Word
import com.example.translator.presentation.states.FavoritesState
import io.reactivex.Observable

class DefaultFavoritesComponent(
    componentContext: ComponentContext,
    private val viewModel: FavoritesViewModel
) : FavoritesComponent, ComponentContext by componentContext {

    override val state: Observable<FavoritesState> = viewModel.state
    override fun removeFavorite(word: Word) = viewModel.removeFavorite(word)
}