package com.example.translator.presentation

import androidx.lifecycle.ViewModel
import com.example.translator.domain.entities.Word
import com.example.translator.domain.usecases.GetFavoritesUseCase
import com.example.translator.domain.usecases.RemoveFromFavoritesUseCase
import com.example.translator.presentation.states.FavoritesState
import dagger.hilt.android.lifecycle.HiltViewModel
import io.reactivex.Observable
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.subjects.BehaviorSubject
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val getFavoritesUseCase: GetFavoritesUseCase,
    private val removeFromFavoritesUseCase: RemoveFromFavoritesUseCase
) : ViewModel() {

    private val _state = BehaviorSubject.createDefault(FavoritesState())
    val state: Observable<FavoritesState> = _state.hide()

    private val disposable = CompositeDisposable()

    init {
        observeFavorites()
    }

    private fun observeFavorites() {
        val dispose = getFavoritesUseCase()
            .subscribe { favoritesList ->
                _state.onNext(_state.value!!.copy(favorites = favoritesList))
            }
        disposable.add(dispose)
    }

    fun removeFavorite(word: Word) {
        val dispose = removeFromFavoritesUseCase(word)
            .subscribe()
        disposable.add(dispose)
    }

    override fun onCleared() {
        disposable.clear()
        super.onCleared()
    }
}