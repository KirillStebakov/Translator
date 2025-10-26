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
import com.example.translator.presentation.ViewModelFactory
import com.example.translator.ui.content.RootContent
import com.example.translator.ui.theme.TranslatorTheme
import javax.inject.Inject

class MainActivity : ComponentActivity() {

    @Inject
    lateinit var viewModelFactory: ViewModelFactory
    private val component by lazy {
        (application as TranslatorApp).component
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        component.inject(this)
        val historyVm: HistoryViewModel by viewModels {viewModelFactory}
        val favoritesVm: FavoritesViewModel by viewModels {viewModelFactory}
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