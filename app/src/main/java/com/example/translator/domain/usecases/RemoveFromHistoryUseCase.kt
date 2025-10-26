package com.example.translator.domain.usecases

import com.example.translator.domain.Repository
import com.example.translator.domain.entities.Word
import io.reactivex.Completable

class RemoveFromHistoryUseCase(
    private val repository: Repository
) {
    operator fun invoke(word: Word): Completable {
       return repository.removeFromHistory(word)
    }
}