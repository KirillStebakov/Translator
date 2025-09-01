package com.example.kasperskytask.domain

import com.example.kasperskytask.domain.entities.Word

interface Repository {
    suspend fun searchWord(word: String): Word?
    suspend fun getHistory(): List<Word>
    suspend fun addToHistory(word: Word)
    suspend fun removeFromHistory(word: Word)

    suspend fun getFavorites(): List<Word>
    suspend fun addToFavorites(word: Word)
    suspend fun removeFromFavorites(word: Word)
}