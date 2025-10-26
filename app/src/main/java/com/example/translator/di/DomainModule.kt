package com.example.translator.di

import com.example.translator.domain.Repository
import com.example.translator.domain.usecases.AddToFavoritesUseCase
import com.example.translator.domain.usecases.AddToHistoryUseCase
import com.example.translator.domain.usecases.ClearHistoryUseCase
import com.example.translator.domain.usecases.GetFavoritesUseCase
import com.example.translator.domain.usecases.GetHistoryUseCase
import com.example.translator.domain.usecases.RemoveFromFavoritesUseCase
import com.example.translator.domain.usecases.RemoveFromHistoryUseCase
import com.example.translator.domain.usecases.SearchWordUseCase
import dagger.Module
import dagger.Provides

@Module
interface DomainModule {
    companion object {
        @Provides
        fun provideSearchWordUseCase(repo: Repository) = SearchWordUseCase(repo)

        @Provides
        fun provideGetHistoryUseCase(repo: Repository) = GetHistoryUseCase(repo)

        @Provides
        fun provideAddToHistoryUseCase(repo: Repository) = AddToHistoryUseCase(repo)

        @Provides
        fun provideRemoveFromHistoryUseCase(repo: Repository) =
            RemoveFromHistoryUseCase(repo)

        @Provides
        fun provideGetFavoritesUseCase(repo: Repository) = GetFavoritesUseCase(repo)

        @Provides
        fun provideAddToFavoritesUseCase(repo: Repository) = AddToFavoritesUseCase(repo)

        @Provides
        fun provideRemoveFromFavoritesUseCase(repo: Repository) =
            RemoveFromFavoritesUseCase(repo)

        @Provides
        fun provideClearHistoryUseCase(repo: Repository) =
            ClearHistoryUseCase(repo)
    }
}