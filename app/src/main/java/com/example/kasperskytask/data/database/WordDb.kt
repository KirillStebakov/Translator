package com.example.kasperskytask.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words")
data class WordDb(
    @PrimaryKey val id: Long,
    val text: String,
    val translation: String,
    val isFavorite: Boolean,
    val createdAt: Long = System.currentTimeMillis()
)