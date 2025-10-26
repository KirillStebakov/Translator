package com.example.translator.presentation

import androidx.lifecycle.ViewModel
import com.example.translator.domain.entities.Word
import com.example.translator.domain.usecases.AddToFavoritesUseCase
import com.example.translator.domain.usecases.ClearHistoryUseCase
import com.example.translator.domain.usecases.GetHistoryUseCase
import com.example.translator.domain.usecases.RemoveFromFavoritesUseCase
import com.example.translator.domain.usecases.RemoveFromHistoryUseCase
import com.example.translator.domain.usecases.SearchWordUseCase
import com.example.translator.presentation.states.HistoryState
import com.example.translator.presentation.states.SideEffectEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import io.reactivex.Observable
import io.reactivex.Single
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.schedulers.Schedulers
import io.reactivex.subjects.BehaviorSubject
import io.reactivex.subjects.PublishSubject
import retrofit2.HttpException
import java.io.IOException
import java.util.concurrent.TimeUnit
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val searchWordUseCase: SearchWordUseCase,
    private val getHistoryUseCase: GetHistoryUseCase,
    private val addToFavoritesUseCase: AddToFavoritesUseCase,
    private val removeFromFavoritesUseCase: RemoveFromFavoritesUseCase,
    private val clearHistoryUseCase: ClearHistoryUseCase,
    private val removeFromHistoryUseCase: RemoveFromHistoryUseCase
) : ViewModel() {

    private val _query = BehaviorSubject.createDefault("")
    fun onQueryChange(newQuery: String) = _query.onNext(newQuery)

    private val _state = BehaviorSubject.createDefault(HistoryState())
    val state: Observable<HistoryState> = _state.hide()

    private val _events = PublishSubject.create<SideEffectEvent>()
    val events: Observable<SideEffectEvent> = _events.hide()

    private val disposable = CompositeDisposable()

    init {
        observeHistory()
        observeQuery()
    }

    private fun observeHistory() {
        val dispose = getHistoryUseCase()
            .subscribe { history ->
                _state.onNext(_state.value!!.copy(history = history))
            }
        disposable.add(dispose)
    }

    private fun observeQuery() {
        val dispose = _query
            .debounce(1000, TimeUnit.MILLISECONDS)
            .filter { it.isNotEmpty() }
            .distinctUntilChanged()
            .switchMapSingle { query ->
                searchWordUseCase(query)
                    .subscribeOn(Schedulers.io())
                    .observeOn(AndroidSchedulers.mainThread())
                    .doOnSubscribe {
                        _state.value?.let { current ->
                            _state.onNext(current.copy(isLoading = true))
                        }
                    }
                    .doFinally {
                        _state.value?.let { current ->
                            _state.onNext(current.copy(isLoading = false))
                        }
                    }
                    .onErrorResumeNext { e: Throwable ->
                        val event = when (e) {
                            is IOException -> SideEffectEvent.NetworkError
                            is HttpException -> SideEffectEvent.ServerError(e.code())
                            is NullPointerException -> SideEffectEvent.WordNotFound
                            else -> SideEffectEvent.UnknownError
                        }
                        _events.onNext(event)
                        Single.never<Word>()
                    }
            }
            .subscribe()
        disposable.add(dispose)
    }

    fun toggleFavorite(word: Word) {
        val dispose =
            if (word.isFavorite) removeFromFavoritesUseCase(word) else addToFavoritesUseCase(word)
        dispose.subscribe().let { disposable.add(it) }
    }

    fun clearHistory() {
        clearHistoryUseCase()
            .subscribe()
            .let { disposable.add(it) }
    }

    fun removeWordFromHistory(word: Word) {
        removeFromHistoryUseCase(word)
            .subscribe({}, { e -> _events.onNext(SideEffectEvent.UnknownError) })
            .let { disposable.add(it) }
    }

    override fun onCleared() {
        disposable.clear()
        super.onCleared()
    }
}

