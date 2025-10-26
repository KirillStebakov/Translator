package com.example.translator.domain.usecases

import com.example.translator.domain.Repository
import com.example.translator.domain.entities.Word
import io.reactivex.Flowable

class GetFavoritesUseCase(
    private val repository: Repository
) {
    operator fun invoke(): Flowable<List<Word>> {
        return repository.getFavorites()
    }
}