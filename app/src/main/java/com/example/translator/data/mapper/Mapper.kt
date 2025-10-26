package com.example.translator.data.mapper

import com.example.translator.data.database.WordDb
import com.example.translator.domain.entities.Word
import javax.inject.Inject

class Mapper @Inject constructor() {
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