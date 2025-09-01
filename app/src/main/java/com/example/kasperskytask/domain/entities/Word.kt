package com.example.kasperskytask.domain.entities

data class Word(
    val id: Long,
    val text: String,
    val translation: String,
    val isFavorite: Boolean = false
)
