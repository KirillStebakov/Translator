package com.example.kasperskytask.presentation.states

sealed interface SideEffectEvent {
    object NetworkError : SideEffectEvent
    data class ServerError(val code: Int) : SideEffectEvent
    object UnknownError : SideEffectEvent
}