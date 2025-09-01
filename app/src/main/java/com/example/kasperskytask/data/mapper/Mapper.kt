package com.example.kasperskytask.data.mapper

import com.example.kasperskytask.data.database.WordDb
import com.example.kasperskytask.domain.entities.Word

class Mapper {
    fun toEntity(wordDb: WordDb) = Word(
        id = wordDb.id,
        text = wordDb.text,
        translation = wordDb.translation,
        isFavorite = wordDb.isFavorite
    )

    fun toDb(word: Word) = WordDb(
        id = word.id,
        text = word.text,
        translation = word.translation,
        isFavorite = word.isFavorite
    )
}