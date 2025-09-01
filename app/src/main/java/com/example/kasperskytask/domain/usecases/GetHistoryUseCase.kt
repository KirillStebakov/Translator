package com.example.kasperskytask.domain.usecases

import com.example.kasperskytask.domain.Repository
import com.example.kasperskytask.domain.entities.Word

class GetHistoryUseCase(
    private val repository: Repository
) {
    suspend operator fun invoke(): List<Word> {
        return repository.getHistory()
    }
}