package com.example.kasperskytask.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kasperskytask.domain.entities.Word
import com.example.kasperskytask.domain.usecases.GetFavoritesUseCase
import com.example.kasperskytask.domain.usecases.RemoveFromFavoritesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val getFavoritesUseCase: GetFavoritesUseCase,
    private val removeFromFavoritesUseCase: RemoveFromFavoritesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(FavoritesState())
    val state: StateFlow<FavoritesState> = _state

    init {
        observeFavorites()
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            getFavoritesUseCase().collect { favoritesList ->
                _state.value = _state.value.copy(favorites = favoritesList)
            }
        }
    }

    fun removeFavorite(word: Word) {
        viewModelScope.launch {
            removeFromFavoritesUseCase(word)
        }
    }
}

data class FavoritesState(
    val favorites: List<Word> = emptyList()
)