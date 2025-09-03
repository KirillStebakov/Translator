package com.example.translator.domain.usecases

import com.example.translator.domain.Repository
import com.example.translator.domain.entities.Word

class AddToFavoritesUseCase(
    private val repository: Repository
) {
    suspend operator fun invoke(word: Word) {
        repository.addToFavorites(word)
    }
}