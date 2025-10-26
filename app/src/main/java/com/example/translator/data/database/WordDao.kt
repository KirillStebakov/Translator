package com.example.translator.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import io.reactivex.Flowable

@Dao
interface WordDao {
    @Query("SELECT * FROM words ORDER BY createdAt DESC")
    fun getHistory(): Flowable<List<WordDb>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(word: WordDb)

    @Delete
    fun delete(word: WordDb)

    @Query("SELECT * FROM words WHERE isFavorite = 1 ORDER BY text ASC")
    fun getFavorites(): Flowable<List<WordDb>>

    @Query("UPDATE words SET isFavorite = :isFavorite WHERE id = :id")
     fun updateFavorite(id: Long, isFavorite: Boolean)

    @Query("DELETE FROM words WHERE isFavorite = 0")
     fun clearHistory()

    @Query("SELECT * FROM words WHERE id = :id LIMIT 1")
     fun getWordById(id: Long): WordDb?
}