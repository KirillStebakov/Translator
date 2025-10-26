package com.example.translator.domain.usecases

import com.example.translator.domain.Repository
import com.example.translator.domain.entities.Word
import io.reactivex.Completable

class RemoveFromFavoritesUseCase(
    private val repository: Repository
) {
    operator fun invoke(word: Word): Completable {
        return repository.removeFromFavorites(word)
    }
}