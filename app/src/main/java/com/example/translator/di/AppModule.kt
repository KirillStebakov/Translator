
package com.example.translator.di
/*
import android.content.Context
import androidx.room.Room
import com.example.translator.data.RepositoryImpl
import com.example.translator.data.database.AppDatabase
import com.example.translator.data.database.WordDao
import com.example.translator.data.mapper.Mapper
import com.example.translator.data.network.api.ApiService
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
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient =
        OkHttpClient.Builder().addInterceptor(
            HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
        ).build()

    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://dictionary.skyeng.ru/api/public/v1/")
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(RxJava2CallAdapterFactory.create())
            .client(client)
            .build()

    @Provides
    @Singleton
    fun provideDictionaryApi(retrofit: Retrofit): ApiService =
        retrofit.create(ApiService::class.java)

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "main.db"
        )
            .build()

    @Provides
    fun provideWordDao(db: AppDatabase): WordDao = db.wordDao()

    @Provides
    @Singleton
    fun provideMapper(): Mapper = Mapper()

    @Provides
    @Singleton
    fun provideDictionaryRepository(api: ApiService, dao: WordDao, mapper: Mapper): Repository =
        RepositoryImpl(
            api = api,
            wordDao = dao,
            mapper = mapper
        )

    @Provides
    @Singleton
    fun provideSearchWordUseCase(repo: Repository) = SearchWordUseCase(repo)

    @Provides
    @Singleton
    fun provideGetHistoryUseCase(repo: Repository) = GetHistoryUseCase(repo)

    @Provides
    @Singleton
    fun provideAddToHistoryUseCase(repo: Repository) = AddToHistoryUseCase(repo)

    @Provides
    @Singleton
    fun provideRemoveFromHistoryUseCase(repo: Repository) =
        RemoveFromHistoryUseCase(repo)

    @Provides
    @Singleton
    fun provideGetFavoritesUseCase(repo: Repository) = GetFavoritesUseCase(repo)

    @Provides
    @Singleton
    fun provideAddToFavoritesUseCase(repo: Repository) = AddToFavoritesUseCase(repo)

    @Provides
    @Singleton
    fun provideRemoveFromFavoritesUseCase(repo: Repository) =
        RemoveFromFavoritesUseCase(repo)

    @Provides
    @Singleton
    fun provideClearHistoryUseCase(repo: Repository) =
        ClearHistoryUseCase(repo)
}*/
