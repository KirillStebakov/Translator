package com.example.kasperskytask.data

import com.example.kasperskytask.data.database.WordDao
import com.example.kasperskytask.data.mapper.Mapper
import com.example.kasperskytask.data.network.api.ApiService
import com.example.kasperskytask.domain.Repository
import com.example.kasperskytask.domain.entities.Word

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

    override suspend fun getHistory(): List<Word> =
        wordDao.getAll().map { mapper.toEntity(it) }

    override suspend fun addToHistory(word: Word) {
        wordDao.insert(mapper.toDb(word))
    }

    override suspend fun removeFromHistory(word: Word) {
        wordDao.delete(mapper.toDb(word))
    }

    override suspend fun getFavorites(): List<Word> =
        wordDao.getFavorites().map { mapper.toEntity(it) }

    override suspend fun addToFavorites(word: Word) {
        wordDao.updateFavorite(word.id, true)
    }

    override suspend fun removeFromFavorites(word: Word) {
        wordDao.updateFavorite(word.id, false)
    }
}