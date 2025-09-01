package com.example.kasperskytask.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WordDao {
    @Query("SELECT * FROM words ORDER BY createdAt DESC")
    fun getHistory(): Flow<List<WordDb>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(word: WordDb)

    @Delete
    suspend fun delete(word: WordDb)

    @Query("SELECT * FROM words WHERE isFavorite = 1 ORDER BY text ASC")
    fun getFavorites(): Flow<List<WordDb>>

    @Query("UPDATE words SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun updateFavorite(id: Long, isFavorite: Boolean)

    @Query("DELETE FROM words WHERE isFavorite = 0")
    suspend fun clearHistory()

    @Query("SELECT * FROM words WHERE id = :id LIMIT 1")
    suspend fun getWordById(id: Long): WordDb?
}