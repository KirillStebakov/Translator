package com.example.translator.domain.entities

data class Word(
    val id: Long,
    val text: String,
    val translation: String,
    val isFavorite: Boolean = false
)
