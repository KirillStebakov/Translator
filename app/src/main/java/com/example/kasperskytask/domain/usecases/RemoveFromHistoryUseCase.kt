package com.example.kasperskytask.domain.usecases

import com.example.kasperskytask.domain.Repository
import com.example.kasperskytask.domain.entities.Word

class RemoveFromHistoryUseCase(
    private val repository: Repository
) {
    suspend operator fun invoke(word: Word) {
        repository.removeFromHistory(word)
    }
}