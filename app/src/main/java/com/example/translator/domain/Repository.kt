package com.example.translator.domain

import com.example.translator.domain.entities.Word
import io.reactivex.Completable
import io.reactivex.Flowable
import io.reactivex.Single

interface Repository {
    fun searchWord(word: String): Single<Word?>
    fun getHistory(): Flowable<List<Word>>
    fun addToHistory(word: Word): Completable
    fun removeFromHistory(word: Word): Completable
    fun getFavorites(): Flowable<List<Word>>
    fun addToFavorites(word: Word): Completable
    fun removeFromFavorites(word: Word): Completable
    fun clearHistory(): Completable
}