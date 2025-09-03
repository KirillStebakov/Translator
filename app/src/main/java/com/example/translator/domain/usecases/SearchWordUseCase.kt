package com.example.translator.domain.usecases

import com.example.translator.domain.Repository
import com.example.translator.domain.entities.Word

class SearchWordUseCase(
    private val repository: Repository
) {
    suspend operator fun invoke(query: String): Word? {
        return repository.searchWord(query)?.also {
            repository.addToHistory(it)
        }
    }
}