package com.example.translator.domain.usecases

import com.example.translator.domain.Repository

class ClearHistoryUseCase (
    private val repository: Repository
) {
    suspend operator fun invoke() {
        repository.clearHistory()
    }
}