package com.example.translator.domain.usecases

import com.example.translator.domain.Repository
import com.example.translator.domain.entities.Word
import io.reactivex.Single

class SearchWordUseCase(
    private val repository: Repository
) {
    operator fun invoke(query: String): Single<Word?> {
        return repository.searchWord(query).flatMap {
            repository.addToHistory(it)
                .andThen(Single.just(it))
        }
    }
}