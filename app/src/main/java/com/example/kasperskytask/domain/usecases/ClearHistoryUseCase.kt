package com.example.kasperskytask.domain.usecases

import com.example.kasperskytask.domain.Repository

class ClearHistoryUseCase (
    private val repository: Repository
) {
    suspend operator fun invoke() {
        repository.clearHistory()
    }
}