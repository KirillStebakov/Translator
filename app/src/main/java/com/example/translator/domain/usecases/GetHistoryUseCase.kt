package com.example.translator.domain.usecases

import com.example.translator.domain.Repository
import com.example.translator.domain.entities.Word
import kotlinx.coroutines.flow.Flow

class GetHistoryUseCase(
    private val repository: Repository
) {
    operator fun invoke(): Flow<List<Word>> {
        return repository.getHistory()
    }
}