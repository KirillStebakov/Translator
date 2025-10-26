package com.example.translator.domain.usecases

import com.example.translator.domain.Repository
import io.reactivex.Completable

class ClearHistoryUseCase (
    private val repository: Repository
) {
    operator fun invoke() : Completable {
       return repository.clearHistory()
    }
}