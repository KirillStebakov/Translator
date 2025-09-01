package com.example.kasperskytask.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface WordDao {
    @Query("SELECT * FROM words")
    suspend fun getAll(): List<WordDb>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(word: WordDb)

    @Delete
    suspend fun delete(word: WordDb)

    @Query("SELECT * FROM words WHERE isFavorite = 1")
    suspend fun getFavorites(): List<WordDb>

    @Query("UPDATE words SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun updateFavorite(id: Long, isFavorite: Boolean)
}