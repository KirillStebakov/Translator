package com.example.translator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.remember
import com.arkivanov.decompose.defaultComponentContext
import com.example.translator.presentation.DefaultFavoritesComponent
import com.example.translator.presentation.DefaultHistoryComponent
import com.example.translator.presentation.DefaultRootComponent
import com.example.translator.presentation.FavoritesViewModel
import com.example.translator.presentation.HistoryViewModel
import com.example.translator.ui.content.RootContent
import com.example.translator.ui.theme.TranslatorTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val historyVm: HistoryViewModel by viewModels()
        val favoritesVm: FavoritesViewModel by viewModels()
        setContent {

            val root = remember {
                DefaultRootComponent(
                    componentContext = defaultComponentContext(),
                    historyFactory = { DefaultHistoryComponent(it, historyVm) },
                    favoritesFactory = { DefaultFavoritesComponent(it, favoritesVm) }
                )
            }
            TranslatorTheme {
                RootContent(root)
            }

        }
    }
}