package com.example.kasperskytask.domain.usecases

import com.example.kasperskytask.domain.Repository
import com.example.kasperskytask.domain.entities.Word
import kotlinx.coroutines.flow.Flow

class GetFavoritesUseCase(
    private val repository: Repository
) {
    operator fun invoke(): Flow<List<Word>> {
        return repository.getFavorites()
    }
}