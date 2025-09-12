package com.example.translator.presentation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.DelicateDecomposeApi
import com.arkivanov.decompose.router.stack.ChildStack
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.bringToFront
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.value.Value
import kotlinx.serialization.Serializable

class DefaultRootComponent(
    componentContext: ComponentContext,
    private val historyFactory: (ComponentContext) -> HistoryComponent,
    private val favoritesFactory: (ComponentContext) -> FavoritesComponent
) : RootComponent, ComponentContext by componentContext {

    private val navigation = StackNavigation<Config>()

    override val stack: Value<ChildStack<*, RootComponent.Child>> =
        childStack(
            source = navigation,
            initialConfiguration = Config.History,
            handleBackButton = true,
            childFactory = ::createChild,
            serializer = Config.serializer(),
        )

    private fun createChild(config: Config, ctx: ComponentContext) = when (config) {
        Config.History -> RootComponent.Child.History(historyFactory(ctx))
        Config.Favorites -> RootComponent.Child.Favorites(favoritesFactory(ctx))
    }

    @OptIn(DelicateDecomposeApi::class)
    override fun selectTab(tab: RootComponent.Tab) {
        when (tab) {
            RootComponent.Tab.HISTORY -> navigation.bringToFront(Config.History)
            RootComponent.Tab.FAVORITES -> navigation.bringToFront(Config.Favorites)
        }
    }

    @Serializable
    private sealed class Config {
        @Serializable
        object History : Config()

        @Serializable
        object Favorites : Config()
    }
}