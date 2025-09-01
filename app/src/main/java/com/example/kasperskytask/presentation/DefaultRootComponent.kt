package com.example.kasperskytask.presentation

import com.arkivanov.decompose.ComponentContext
import com.arkivanov.decompose.DelicateDecomposeApi
import com.arkivanov.decompose.router.stack.StackNavigation
import com.arkivanov.decompose.router.stack.bringToFront
import com.arkivanov.decompose.router.stack.childStack
import com.arkivanov.decompose.value.Value
import com.arkivanov.decompose.value.operator.map
import kotlinx.serialization.Serializable

class DefaultRootComponent(
    componentContext: ComponentContext,
    private val historyFactory: (ComponentContext) -> HistoryComponent,
    private val favoritesFactory: (ComponentContext) -> FavoritesComponent
) : RootComponent, ComponentContext by componentContext {

    private val navigation = StackNavigation<Config>()

    override val stack: Value<RootComponent.Child> =
        childStack(
            source = navigation,
            initialConfiguration = Config.History,
            handleBackButton = true,
            childFactory = ::createChild,
            serializer = Config.serializer(),
        ).map { stack ->
            when (stack.active.configuration) {
                is Config.History -> RootComponent.Child.History(historyFactory(componentContext))
                is Config.Favorites -> RootComponent.Child.Favorites(
                    favoritesFactory(
                        componentContext
                    )
                )
            }
        }

    private fun createChild(config: Config, ctx: ComponentContext) = when (config) {
        Config.History -> historyFactory(ctx)
        Config.Favorites -> favoritesFactory(ctx)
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