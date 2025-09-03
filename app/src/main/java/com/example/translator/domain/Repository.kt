package com.example.translator.domain

import com.example.translator.domain.entities.Word
import kotlinx.coroutines.flow.Flow

interface Repository {
    suspend fun searchWord(word: String): Word?
    fun getHistory(): Flow<List<Word>>
    suspend fun addToHistory(word: Word)
    suspend fun removeFromHistory(word: Word)
    fun getFavorites(): Flow<List<Word>>
    suspend fun addToFavorites(word: Word)
    suspend fun removeFromFavorites(word: Word)
    suspend fun clearHistory()
}