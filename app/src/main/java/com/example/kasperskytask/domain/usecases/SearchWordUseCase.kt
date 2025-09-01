package com.example.kasperskytask.domain.usecases

import com.example.kasperskytask.domain.Repository
import com.example.kasperskytask.domain.entities.Word

class SearchWordUseCase(
    private val repository: Repository
) {
    suspend operator fun invoke(query: String): Word? {
        return repository.searchWord(query)?.also {
            repository.addToHistory(it)
        }
    }
}