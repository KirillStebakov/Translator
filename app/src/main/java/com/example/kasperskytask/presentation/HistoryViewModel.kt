package com.example.kasperskytask.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kasperskytask.domain.entities.Word
import com.example.kasperskytask.domain.usecases.AddToFavoritesUseCase
import com.example.kasperskytask.domain.usecases.GetHistoryUseCase
import com.example.kasperskytask.domain.usecases.RemoveFromFavoritesUseCase
import com.example.kasperskytask.domain.usecases.SearchWordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val searchWordUseCase: SearchWordUseCase,
    private val getHistoryUseCase: GetHistoryUseCase,
    private val addToFavoritesUseCase: AddToFavoritesUseCase,
    private val removeFromFavoritesUseCase: RemoveFromFavoritesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HistoryState())
    val state: StateFlow<HistoryState> = _state

    init {
        loadHistory()
    }

    fun loadHistory() {
        viewModelScope.launch {
            val history = getHistoryUseCase()
            _state.value = _state.value.copy(history = history)
        }
    }

    fun search(query: String) {
        viewModelScope.launch {
            val word = searchWordUseCase(query)
            if (word != null) loadHistory()
        }
    }

    fun toggleFavorite(word: Word) {
        viewModelScope.launch {
            if (word.isFavorite) {
                removeFromFavoritesUseCase(word)
            } else {
                addToFavoritesUseCase(word)
            }
            loadHistory()
        }
    }
}

data class HistoryState(
    val history: List<Word> = emptyList(),
    val isLoading: Boolean = false
)