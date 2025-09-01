package com.example.kasperskytask.ui.content

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.example.kasperskytask.presentation.RootComponent

@Composable
fun RootContent(root: RootComponent) {
    val childStack by root.stack.subscribeAsState()

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = childStack is RootComponent.Child.History,
                    onClick = { root.selectTab(RootComponent.Tab.HISTORY) },
                    icon = { Icon(Icons.AutoMirrored.Filled.List, contentDescription = "History") },
                    label = { Text("History") }
                )
                NavigationBarItem(
                    selected = childStack is RootComponent.Child.Favorites,
                    onClick = { root.selectTab(RootComponent.Tab.FAVORITES) },
                    icon = { Icon(Icons.Default.Star, contentDescription = "Favorites") },
                    label = { Text("Favorites") }
                )
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding)) {
            when (val c = childStack) {
                is RootComponent.Child.History -> HistoryScreen(c.component)
                is RootComponent.Child.Favorites -> FavoritesScreen(c.component)
            }
        }
    }
}