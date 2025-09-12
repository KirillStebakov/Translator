package com.example.translator.ui.content

import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.arkivanov.decompose.extensions.compose.stack.Children
import com.arkivanov.decompose.extensions.compose.stack.animation.fade
import com.arkivanov.decompose.extensions.compose.stack.animation.stackAnimation
import com.arkivanov.decompose.extensions.compose.subscribeAsState
import com.example.translator.R
import com.example.translator.presentation.RootComponent

@Composable
fun RootContent(root: RootComponent, modifier: Modifier = Modifier) {
    val childStack by root.stack.subscribeAsState()
    val snackBarHostState = remember { SnackbarHostState() }
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = childStack.active.instance is RootComponent.Child.History,
                    onClick = { root.selectTab(RootComponent.Tab.HISTORY) },
                    icon = {
                        Icon(
                            Icons.AutoMirrored.Filled.List,
                            contentDescription = stringResource(R.string.search)
                        )
                    },
                    label = { Text(stringResource(R.string.search)) }
                )
                NavigationBarItem(
                    selected = childStack.active.instance is RootComponent.Child.Favorites,
                    onClick = { root.selectTab(RootComponent.Tab.FAVORITES) },
                    icon = {
                        Icon(
                            Icons.Default.Star,
                            contentDescription = stringResource(R.string.favorites)
                        )
                    },
                    label = { Text(stringResource(R.string.favorites)) }
                )
            }
        },
        snackbarHost = {
            SnackbarHost(
                hostState = snackBarHostState,
                modifier = modifier
            )
        },
        modifier = modifier.imePadding()
    ) { padding ->
        Children(
            stack = root.stack,
            modifier = modifier.padding(padding),
            animation = stackAnimation(fade()),
        ) {
            when (val child = it.instance) {
                is RootComponent.Child.Favorites -> FavoritesScreen(
                    component = child.component,
                    modifier = modifier
                )
                is RootComponent.Child.History -> HistoryScreen(
                    component = child.component,
                    modifier = modifier,
                    snackBarHostState = snackBarHostState
                )
            }
        }
    }
}