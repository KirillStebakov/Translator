package com.example.translator.data

import com.example.translator.data.database.WordDao
import com.example.translator.data.mapper.Mapper
import com.example.translator.data.network.api.ApiService
import com.example.translator.domain.Repository
import com.example.translator.domain.entities.Word
import io.reactivex.Completable
import io.reactivex.Flowable
import io.reactivex.Single
import io.reactivex.schedulers.Schedulers
import javax.inject.Inject

class RepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val wordDao: WordDao,
    private val mapper: Mapper
) : Repository {

    override fun searchWord(word: String): Single<Word?> {
        return api.searchWord(word)
            .map { response ->
                val apiWord = response.firstOrNull() ?: return@map null
                val translation = apiWord.meanings.firstOrNull()?.translation?.text ?: ""
                Word(
                    id = apiWord.id,
                    text = apiWord.text,
                    translation = translation,
                    isFavorite = false
                )
            }
    }

    override fun getHistory(): Flowable<List<Word>> =
        wordDao.getHistory()
            .map { list -> list.map { mapper.toEntity(it) } }

    override fun addToHistory(word: Word): Completable {
        return Completable.fromAction {
            val existing = wordDao.getWordById(word.id)
            val wordToSave =
                existing?.copy(createdAt = System.currentTimeMillis()) ?: mapper.toDb(word)
            wordDao.insert(wordToSave)
        }
            .subscribeOn(Schedulers.io())
    }

    override fun removeFromHistory(word: Word): Completable =
        Completable.fromAction { wordDao.delete(mapper.toDb(word)) }
            .subscribeOn(Schedulers.io())

    override fun getFavorites(): Flowable<List<Word>> =
        wordDao.getFavorites()
            .map { list -> list.map { mapper.toEntity(it) } }

    override fun addToFavorites(word: Word): Completable =
        Completable.fromAction { wordDao.updateFavorite(word.id, true) }
            .subscribeOn(Schedulers.io())

    override fun removeFromFavorites(word: Word): Completable =
        Completable.fromAction { wordDao.updateFavorite(word.id, false) }
            .subscribeOn(Schedulers.io())

    override fun clearHistory(): Completable =
        Completable.fromAction { wordDao.clearHistory() }
            .subscribeOn(Schedulers.io())

}