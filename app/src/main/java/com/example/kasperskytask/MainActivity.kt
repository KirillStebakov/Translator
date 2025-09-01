package com.example.kasperskytask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.remember
import com.arkivanov.decompose.defaultComponentContext
import com.example.kasperskytask.domain.usecases.AddToFavoritesUseCase
import com.example.kasperskytask.domain.usecases.GetFavoritesUseCase
import com.example.kasperskytask.domain.usecases.GetHistoryUseCase
import com.example.kasperskytask.domain.usecases.RemoveFromFavoritesUseCase
import com.example.kasperskytask.domain.usecases.SearchWordUseCase
import com.example.kasperskytask.presentation.DefaultFavoritesComponent
import com.example.kasperskytask.presentation.DefaultHistoryComponent
import com.example.kasperskytask.presentation.DefaultRootComponent
import com.example.kasperskytask.presentation.FavoritesViewModel
import com.example.kasperskytask.presentation.HistoryViewModel
import com.example.kasperskytask.ui.content.RootContent
import com.example.kasperskytask.ui.theme.KasperskyTaskTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var searchWordUseCase: SearchWordUseCase
    @Inject lateinit var getHistoryUseCase: GetHistoryUseCase
    @Inject lateinit var addToFavoritesUseCase: AddToFavoritesUseCase
    @Inject lateinit var removeFromFavoritesUseCase: RemoveFromFavoritesUseCase
    @Inject lateinit var getFavoritesUseCase: GetFavoritesUseCase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            val historyVm: HistoryViewModel by viewModels()
            val favoritesVm: FavoritesViewModel by viewModels()

            val root = remember {
                DefaultRootComponent(
                    componentContext = defaultComponentContext(),
                    historyFactory = { DefaultHistoryComponent(it, historyVm) },
                    favoritesFactory = { DefaultFavoritesComponent(it, favoritesVm) }
                )
            }
            KasperskyTaskTheme {
                RootContent(root)
            }

        }
    }
}