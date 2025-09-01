package com.example.kasperskytask.domain.usecases

import com.example.kasperskytask.domain.Repository
import com.example.kasperskytask.domain.entities.Word

class AddToHistoryUseCase(
    private val repository: Repository
) {
    suspend operator fun invoke(word: Word) {
        repository.addToHistory(word)
    }
}