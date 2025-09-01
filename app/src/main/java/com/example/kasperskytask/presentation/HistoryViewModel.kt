package com.example.kasperskytask.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kasperskytask.domain.entities.Word
import com.example.kasperskytask.domain.usecases.AddToFavoritesUseCase
import com.example.kasperskytask.domain.usecases.ClearHistoryUseCase
import com.example.kasperskytask.domain.usecases.GetHistoryUseCase
import com.example.kasperskytask.domain.usecases.RemoveFromFavoritesUseCase
import com.example.kasperskytask.domain.usecases.RemoveFromHistoryUseCase
import com.example.kasperskytask.domain.usecases.SearchWordUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch
import javax.inject.Inject

@OptIn(FlowPreview::class)
@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val searchWordUseCase: SearchWordUseCase,
    private val getHistoryUseCase: GetHistoryUseCase,
    private val addToFavoritesUseCase: AddToFavoritesUseCase,
    private val removeFromFavoritesUseCase: RemoveFromFavoritesUseCase,
    private val clearHistoryUseCase: ClearHistoryUseCase,
    private val removeFromHistoryUseCase: RemoveFromHistoryUseCase
) : ViewModel() {

    private val _query = MutableStateFlow("")
    fun onQueryChange(newQuery: String) {
        _query.value = newQuery
    }

    private val _state = MutableStateFlow(HistoryState())
    val state: StateFlow<HistoryState> = _state.asStateFlow()

    init {
        loadHistory()
        initQuery()
    }

    private fun initQuery() {
        viewModelScope.launch {
            _query
                .debounce(1000)
                .distinctUntilChanged()
                .filter { it.isNotEmpty() }
                .collect { query ->
                    performSearch(query)
                }
        }
    }

    private fun performSearch(query: String) {
        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true)
            searchWordUseCase(query)
            _state.value = _state.value.copy(isLoading = false)
        }
    }

    private fun loadHistory() {
        viewModelScope.launch {
            getHistoryUseCase().collect { history ->
                Log.d("Main", "Invoked")
                _state.value = _state.value.copy(history = history)
            }
        }
    }

    fun toggleFavorite(word: Word) {
        viewModelScope.launch {
            if (word.isFavorite) {
                removeFromFavoritesUseCase(word)
            } else {
                addToFavoritesUseCase(word)
            }
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            clearHistoryUseCase()
        }
    }

    fun removeWordFromHistory(word: Word) {
        viewModelScope.launch {
            removeFromHistoryUseCase(word)
        }
    }
}

data class HistoryState(
    val history: List<Word> = emptyList(),
    val isLoading: Boolean = false
)