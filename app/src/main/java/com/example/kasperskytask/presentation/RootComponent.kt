package com.example.kasperskytask.presentation

import com.arkivanov.decompose.value.Value

interface RootComponent {
    val stack: Value<Child>
    fun selectTab(tab: Tab)

    sealed class Child {
        data class History(val component: HistoryComponent) : Child()
        data class Favorites(val component: FavoritesComponent) : Child()
    }

    enum class Tab {
        HISTORY, FAVORITES
    }
}