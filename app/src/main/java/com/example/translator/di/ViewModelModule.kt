package com.example.translator.di

import androidx.lifecycle.ViewModel
import com.example.translator.presentation.FavoritesViewModel
import com.example.translator.presentation.HistoryViewModel
import dagger.Binds
import dagger.Module
import dagger.multibindings.IntoMap

@Module
interface ViewModelModule {
    @IntoMap
    @ViewModelKey(HistoryViewModel::class)
    @Binds
    fun bindHistoryViewModel(impl: HistoryViewModel): ViewModel

    @IntoMap
    @ViewModelKey(FavoritesViewModel::class)
    @Binds
    fun bindFavoritesViewModel(impl: FavoritesViewModel): ViewModel
}