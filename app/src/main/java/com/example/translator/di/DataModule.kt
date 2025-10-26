package com.example.translator.di

import android.app.Application
import com.example.translator.data.RepositoryImpl
import com.example.translator.data.database.AppDatabase
import com.example.translator.data.database.WordDao
import com.example.translator.data.network.api.ApiFactory
import com.example.translator.data.network.api.ApiService
import com.example.translator.domain.Repository
import dagger.Binds
import dagger.Module
import dagger.Provides

@Module
interface DataModule {
    @ApplicationScope
    @Binds
    fun bindRepository(impl: RepositoryImpl): Repository

    companion object {
        @ApplicationScope
        @Provides
        fun provideWordDao(application: Application): WordDao {
            return AppDatabase.getInstance(application).wordDao()
        }

        @ApplicationScope
        @Provides
        fun provideApiService(): ApiService {
            return ApiFactory.apiService
        }
    }
}