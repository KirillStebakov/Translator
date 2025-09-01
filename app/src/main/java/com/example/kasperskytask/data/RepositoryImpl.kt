package com.example.kasperskytask.data

import com.example.kasperskytask.data.database.WordDao
import com.example.kasperskytask.data.mapper.Mapper
import com.example.kasperskytask.data.network.api.ApiService
import com.example.kasperskytask.domain.Repository
import com.example.kasperskytask.domain.entities.Word
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RepositoryImpl(
    private val api: ApiService,
    private val wordDao: WordDao,
    private val mapper: Mapper
) : Repository {

    override suspend fun searchWord(word: String): Word? {
        val response = api.searchWord(word)
        val apiWord = response.firstOrNull() ?: return null
        val translation = apiWord.meanings.firstOrNull()?.translation?.text ?: ""
        return Word(
            id = apiWord.id,
            text = apiWord.text,
            translation = translation,
            isFavorite = false
        )
    }

    override fun getHistory(): Flow<List<Word>> =
        wordDao.getHistory().map { list -> list.map { mapper.toEntity(it) } }

    override suspend fun addToHistory(word: Word) {
        val existing = wordDao.getWordById(word.id)
        val wordToSave = existing?.copy(createdAt = System.currentTimeMillis()) ?: mapper.toDb(word)
        wordDao.insert(wordToSave)
    }

    override suspend fun removeFromHistory(word: Word) {
        wordDao.delete(mapper.toDb(word))
    }

    override fun getFavorites(): Flow<List<Word>> =
        wordDao.getFavorites().map { list -> list.map { mapper.toEntity(it) } }

    override suspend fun addToFavorites(word: Word) {
        wordDao.updateFavorite(word.id, true)
    }

    override suspend fun removeFromFavorites(word: Word) {
        wordDao.updateFavorite(word.id, false)
    }

    override suspend fun clearHistory() {
        wordDao.clearHistory()
    }
}